/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import java.util.*;
import cartes.*;
import cartes.model.*;

//import strategie.HumaineStrat;

/**
 *
 * @author 21911516
 */

public class MoteurBlackjack {

    /**
     * comme attribute, une liste de joueur,
     * un paquet (creer à travers la factory methode du paquet)
     */

    private Paquet paquet;

    private List<IActeur> joueurs;
    private Croupier croupier;
    private final int NOMBRE_MAIN_INITIALE = 2;

    public MoteurBlackjack(Paquet paquet, Croupier croupier, List<Joueur> participants) {
        this.paquet = paquet;
        this.joueurs = new ArrayList<>();
        this.croupier = croupier;
        // joueurs.add(croupier);
        if (participants != null) {
            joueurs.addAll(participants);
        }
        this.initialiserPartie();
    }

    public Paquet getPaquet() {
        return this.paquet;
    }

    public List<IActeur> getJoueurs() {
        return this.joueurs;
    }

    public Croupier getCroupier() {
        return this.croupier;
    }

    // Permet d'ajouter un joueur dans la liste
    public void ajouterJoueur(Joueur j) {
        this.joueurs.add(j);
    }

    /**
     * Permet de distribuer le nombre de carte de depart aux joueurs
     * dans un jeu de blackjack
     */

    public void distribuerCartesInitiales() {

        // this.joueurs.add(this.croupier);
        for (IActeur joueur : this.joueurs) {
            for (int i = 0; i < NOMBRE_MAIN_INITIALE; i++) {
                // joueur.getMain().ajouterCarteEnDessus(this.main.retirerPremiereCarte());
                joueur.getMain().ajouterCarteEnDessous(this.paquet.retirerPremiereCarte());
            }
        }

    }

    public void initialiserPartie() {
        this.paquet.melangerCarte();
        this.distribuerCartesInitiales();
    }

    /**
     * Permet de savoir si un joueur a fait un blackjack
     */
    public boolean estBlackjack(IActeur joueur) {
        return joueur.getMain().getTaille() == 2 && joueur.valeurMain() == 21;
    }

    /**
     * Permet de savoir si un joueur a depassé un total de 21 points
     */
    public boolean estBust(IActeur joueur) {
        return joueur.valeurMain() > 21;
    }

    /**
     * Permet à un joueur de piocher une carte durant une partie
     */
    public void piocherUneCarte(IActeur joueur) {
        joueur.getMain().ajouterCarteEnDessous(this.paquet.retirerPremiereCarte());
    }

    public void runUnTour() {

        Scanner scanner = new Scanner(System.in);
        System.out.println("========= NOUVEAU TOUR =========");

        // --- TOUR DES JOUEURS ---
        for (IActeur joueur : joueurs) {

            System.out.println("\n--- Tour de " + joueur.getNom() + " ---");

            while (true) {

                System.out.println("Main actuelle : " + joueur.getMain());
                System.out.println("Valeur : " + joueur.valeurMain());

                if (estBlackjack(joueur)) {
                    System.out.println("BLACKJACK !");
                    break;
                }

                if (estBust(joueur)) {
                    System.out.println("BUST !");
                    break;
                }

                // Choix utilisateur
                System.out.print("Action (1=Piocher, 2=Rester): ");
                String choix = scanner.nextLine();

                if ("1".equals(choix)) {
                    this.piocherUneCarte(joueur);
                } else if ("2".equals(choix)) {
                    break;
                } else {
                    System.out.println("Commande invalide.");
                }
            }
        }

        // --- TOUR DU CROUPIER ---
        System.out.println("\n--- Tour du Croupier ---");

        while (croupier.valeurMain() < 17) {

            this.piocherUneCarte(croupier);

            System.out.println("Croupier pioche...");
            System.out.println("Main: " + croupier.getMain());
            System.out.println("Valeur: " + croupier.valeurMain());
        }

        if (estBust(croupier)) {
            System.out.println("CROUPIER BUST !");
        } else {
            System.out.println("Croupier reste avec " + croupier.valeurMain());
        }

        // --- CALCUL DES GAINS ---
        System.out.println("\n=== RESULTATS ===");
        calculerResultats();

        // --- AFFICHAGE FINAL ---
        for (IActeur joueur : joueurs) {

            System.out.println("\n" + joueur.getNom());
            System.out.println("Main: " + joueur.getMain());
            System.out.println("Score: " + joueur.valeurMain());
            System.out.println("Argent restant: " + joueur.getArgent());
        }

        System.out.println("===== FIN DU TOUR =====\n");
    }

    public void gagner(IActeur joueur, double multiplicateur) {
        double somme = joueur.getMise() * multiplicateur;
        joueur.gagner(somme);
    }

    public void recupererMise(IActeur joueur) {
        joueur.gagner(joueur.getMise());
    }

    public void calculerResultats() {

        int scoreCroupier = croupier.valeurMain();
        boolean croupierBust = this.estBust(croupier);

        for (IActeur j : joueurs) {

            if (j == croupier)
                continue;

            int s = j.valeurMain();

            // Cas Bust
            if (this.estBust(j)) {
                j.perdreMise();
                continue;
            }

            // Blackjack naturel
            if (this.estBlackjack(j) && !this.estBlackjack(croupier)) {
                this.gagner(j, 2.5);
                continue;
            }

            // Croupier Bust
            if (croupierBust) {
                this.gagner(j, 2.0);
                continue;
            }

            // Comparaison
            if (s > scoreCroupier) {
                this.gagner(j, 2.0);
            } else if (s == scoreCroupier) {
                this.recupererMise(j);
            } else {
                j.perdreMise();
            }
        }
    }

}
