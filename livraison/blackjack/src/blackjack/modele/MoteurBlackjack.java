/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import java.util.*;
import cartes.*;
import cartes.model.*;
import strategie.HumaineStrat;
import vue.BlackjackGUI;
import vue.InfoVue;

//import strategie.HumaineStrat;

/**
 * Représente le jeu de Blackjack lui-même, gérant l'état global du jeu,
 * la séquence des tours, la distribution des cartes, le calcul des scores
 * et la résolution des résultats.
 * @author 21911516
 */

public class MoteurBlackjack {

    

    private List<Joueur> joueurs;
    private Croupier croupier;
    private final int NOMBRE_MAIN_INITIALE = 2;

    public MoteurBlackjack(Croupier croupier, List<Joueur> participants) throws BJException {
        if (croupier == null || participants == null || participants.isEmpty()) {
            new BJException("Paramètres invalides");
        }
        this.joueurs = new ArrayList<>();
        this.croupier = croupier;
        // joueurs.add(croupier);
        if (participants != null) {
            joueurs.addAll(participants);
        }
    }

    

    public List<Joueur> getJoueurs() {
        return this.joueurs;
    }

    public Croupier getCroupier() {
        return this.croupier;
    }

    // Permet d'ajouter un joueur dans la liste
    public void ajouterJoueur(Joueur j) {
        this.joueurs.add(j);
    }

    

    public void initialiserPartie() throws BJException{
        this.croupier.melangerPaquet();
        this.ramasserCarte(); // Assure que toutes les mains sont vides
        
        // Distribution (une carte chacun)
        for (Joueur joueur : this.joueurs) {
            this.croupier.donnerCarte(joueur, 1);
        }
        
        // Carte du croupier (visible)
        this.croupier.choisirUneCarte(); 
        
        // Distribution (seconde carte chacun)
        for (Joueur joueur : this.joueurs) {
            this.croupier.donnerCarte(joueur, 1);
        }
    }

    /**
     * Ramasse toutes les cartes de la main du Croupier et de tous les Joueurs
     * et les place dans la poche visible du Croupier (la défausse temporaire).
     * Les scores et mains des acteurs sont réinitialisés.
     */
    public void ramasserCarte() {
        // Ramasse les cartes du Croupier
        for (Carte carte : this.croupier.getMain().getListeCartes()) {
            this.croupier.getPocheVisible().ajouterCarteEnDessous(carte);
        }
        this.croupier.getMain().viderPaquet();
        this.croupier.setScore(0);

        // Ramasse les cartes des Joueurs
        for (Joueur joueur : this.joueurs) {
            for (Carte carte : joueur.getMain().getListeCartes()) {
                this.croupier.getPocheVisible().ajouterCarteEnDessous(carte);
            }
            joueur.getMain().viderPaquet();
            joueur.setScore(0);
        }
    }

    

    

    /**
     * Exécute le déroulement d'une manche complète de Blackjack.
     * Gère l'initialisation, le tour des joueurs, le tour du croupier,
     * et le calcul des résultats.
     *
     * @param gui L'interface graphique utilisée pour interagir avec le joueur humain et rafraîchir la vue.
     */
    public void runUnTour(BlackjackGUI gui) {

        boolean croupierMustPlay = true;
        try {
            this.initialiserPartie();
        } catch (BJException e) {
            e.printStackTrace();
        }

        // --- Tour des joueurs ---
        for (Joueur joueur : joueurs) {
            // Un joueur avec Blackjack initial passe son tour.
            if (joueur.estBlackjack()) {
                continue;
            }

            boolean termine = false;
            while (!termine && !joueur.estBust() && !joueur.getAbandon()) {

                Action action = null;

                // 1. Détermination de l'action (Humain ou IA)
                if (joueur.getStrategie() instanceof HumaineStrat) {
                    gui.setActionChoisie(null);
                    // Attente passive de l'action de l'utilisateur via l'IHM
                    synchronized (gui) {
                        try {
                            gui.wait(); 
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    }
                    action = gui.getActionChoisie();
                } else {
                    // IA joue
                    action = joueur.play(this.croupier);
                }

                // 2. Traitement de l’action
                switch (action) {
                    case DEMANDER_UNE_CARTE: // Hit
                        try {
                            this.croupier.donnerCarte(joueur, 1);
                        } catch (BJException e) {
                            System.out.println("Pas assez de carte de disponible");
                            return;
                        }
                        // Si l'unique joueur en jeu a busté, le croupier n'a pas besoin de révéler sa carte cachée.
                        if(joueur.estBust() && this.joueurs.size()==1){
                            croupierMustPlay = false;    
                        }
                        break;
                    case NE_RIEN_FAIRE: // Stand
                        termine = true;
                        break;
                    case ABANDONNER: // Surrender
                        if(joueur.getNbCarte()==2){
                            // Le joueur gagne 0.5f fois la mise (récupère la moitié)
                            joueur.gagnerMise(0.5f); 
                            joueur.setAbandon(true);
                            new InfoVue(gui, joueur.getNom() + " a abandonné.");

                            // Si c'est le seul joueur, le croupier n'a plus à jouer.
                            if(this.joueurs.size()==1){
                                croupierMustPlay = false;
                            }
                        }else{
                            new InfoVue(gui,"Vous ne pouvez plus abandonner " + joueur.getNom());
                        }
                        termine = true; // Fin du tour après l'abandon
                        break;
                    case DOUBLER_SA_MISE: // Double Down
                        joueur.miser(joueur.getMise().getMontant()); // Double la mise
                        try {
                            this.croupier.donnerCarte(joueur, 1); // Tire une et unique carte
                        } catch (BJException e) {
                            e.printStackTrace();
                        }
                        termine = true; // Fin du tour après le doublement
                        break;

                }

                gui.rafraichirTout();

                // Délai pour la fluidité visuelle
                try {
                    Thread.sleep(500);
                } catch (InterruptedException ignored) {
                     Thread.currentThread().interrupt();
                }
            }
        }
         
        // --- Tour du croupier ---
        boolean fin = false;
        while (croupierMustPlay && !fin && !croupier.estBust()) {
            Action act = this.croupier.play(this.croupier); // CroupierIA décide
            if (act == Action.DEMANDER_UNE_CARTE) {
                this.croupier.choisirUneCarte();
            } else {
                fin = true; // Croupier fait Stand
            }
            gui.rafraichirTout();
            try {
                Thread.sleep(500);
            } catch (InterruptedException ignored) {
                 Thread.currentThread().interrupt();
            }
        }

        // --- Résultats finaux ---
        gui.rafraichirTout();
        calculerResultats(gui);
    }

    // public void gagner(IActeur joueur, double multiplicateur) {
    //     double somme = joueur.getMise() * multiplicateur;
    //     joueur.gagner(somme);
    // }

    // public void recupererMise(IActeur joueur) {
    //     joueur.gagner(joueur.getMise());
    // }

    public void calculerResultats(BlackjackGUI gui) {

        int scoreCroupier = croupier.getScore();
        for (Joueur joueur : joueurs) {
            if(!joueur.getAbandon()){
                int valeurJoueur = joueur.getScore();

                if (joueur.estBust()) {
                    croupier.getArgent().setArgent(croupier.getArgent().getMontant()+ joueur.getMise().getMontant());
                    joueur.perdreMise();
                    new InfoVue(gui, joueur.getNom() + " a perdu (BUST).");
                } else if (croupier.estBust()) {
                    // Croupier a Bust, tous les joueurs actifs gagnent
                    float multiplicateur = joueur.estBlackjack() ? 2.5f : 2.0f;
                    joueur.gagnerMise(multiplicateur);
                    String message = joueur.estBlackjack() ? " a gagné par Blackjack (Croupier BUST)." : " a gagné (Croupier BUST).";
                    new InfoVue(gui, joueur.getNom() + message);
                } else if (joueur.estBlackjack() && !croupier.estBlackjack()) {
                    // Le joueur a Blackjack et le Croupier n'en a pas (paie 3:2)
                    joueur.gagnerMise(2.5f); 
                    new InfoVue(gui, joueur.getNom() + " a gagné par Blackjack.");
                } else if (valeurJoueur > scoreCroupier) {
                    // Le joueur a un score plus élevé (paie 2:1)
                    joueur.gagnerMise(2.0f);
                    new InfoVue(gui, joueur.getNom() + " a gagné.");
                } else if (valeurJoueur == scoreCroupier) {
                    // Égalité (Push)
                    joueur.recupererMise(); 
                    new InfoVue(gui, "Égalité entre " + joueur.getNom() + " et le croupier.");
                } else {
                    // Le joueur perd (Score inférieur ou Croupier a Blackjack)
                    this.croupier.getArgent();
                    croupier.getArgent().setArgent(croupier.getArgent().getMontant()+ joueur.getMise().getMontant());
                    joueur.perdreMise();
                    new InfoVue(gui, joueur.getNom() + " perd contre le croupier.");
                }
            } else {
                // Si le joueur avait abandonné, réinitialise l'état d'abandon pour la prochaine manche.
                joueur.setAbandon(false); 
            }
        }
        gui.setMiser(false);
    }

    


    /**
     * Demande à toutes les IA de placer leur mise pour la manche.
     * Cette méthode est ignorée pour les joueurs humains (ils misent via l'IHM).
     */
    public void faireMiserIA(){
        for(Joueur joueur : this.joueurs){
            if(!(joueur.getStrategie() instanceof HumaineStrat)){
                joueur.miser(joueur.getStrategie().miser(joueur));
            }
        }
    }

    /**
     * Vérifie si tous les participants sont des IA.
     *
     * @return {@code true} si aucun joueur n'a de stratégie {@link Humain}, {@code false} sinon.
     */
    public boolean queDesIA(){
        boolean reponse=true;
        for(Joueur joueur : this.joueurs){
            if(joueur.getStrategie() instanceof HumaineStrat){
                reponse=false;
            }
        }
        return reponse;
    }

}


