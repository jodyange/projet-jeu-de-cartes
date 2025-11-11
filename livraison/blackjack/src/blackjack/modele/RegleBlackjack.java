/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import java.util.*;

import cartes.*;
import cartes.model.*;
import strategie.HumaineStrat;

/**
 *
 * @author 21911516
 */

public class RegleBlackjack {

    /**
     * comme attribute, une liste de joueur,
     * un paquet (creer à travers la factory methode du paquet)
     */
    private Paquet main;
    private List<Joueur> joueurs;
    private Croupier croupier;
    private final int NOMBRE_MAIN_INITIALE = 2;
    private Joueur j;

    public RegleBlackjack() {
        this.main = FactoryPaquet.createPaquet52Carte();
        this.joueurs = new ArrayList<>();
        this.croupier = croupier;
        this.joueurs.add(this.croupier);
        this.initialiserPartie();
    }

    public RegleBlackjack(Joueur j, Croupier croupier, Paquet main) {
        this.main = main;
        this.j = j;
        this.croupier = croupier;
        this.joueurs = new ArrayList<>();
        this.joueurs.add(this.croupier);
        this.joueurs.add(j);
    }

    public Paquet getMain() {
        return this.main;
    }

    public List<Joueur> getJoueurs() {
        return this.joueurs;
    }

    public Croupier getCroupier() {
        return this.croupier;
    }

    public Joueur getJoueur() {
        return this.j;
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

        this.joueurs.add(this.croupier);
        for (Acteur joueur : this.joueurs) {
            for (int i = 0; i < NOMBRE_MAIN_INITIALE; i++) {
                joueur.getMain().ajouterCarteAuDessus(this.main.retirerPremiereCarte());
            }
        }

    }

    /**
     * Cette methode permet d'extraire la valeur associer à une carte.
     *
     * @param main
     * @return la valeur de la carte.
     */
    public int valeurMain(Acteur joueur) {
        int valeurTotal = 0;
        int asValeur = 0;

        for (Carte c : joueur.getMain().getListeCartes()) {

            int valeur = this.valeurDeLaCarte(c);

            if (valeur == 11) {
                asValeur++;
            }

            valeurTotal += valeur;
        }
        // valeur de As passe de 11 à 1 si dépassement
        while (valeurTotal > 21 && asValeur > 0) {
            valeurTotal -= 10; // 11 -> 1
            asValeur--;
        }
        return valeurTotal;
    }

    private int valeurDeLaCarte(Carte c) {

        String hauteur = c.getHauteur().toLowerCase();
        if (hauteur.equals("valet") || hauteur.equals("dame") || hauteur.equals("roi")) {
            return 10;
        } else if (hauteur.equals("as")) {
            return 11;
        } else {
            return Integer.parseInt(hauteur);
        }
    }

    /**
     * Permet de savoir si un joueur a fait un blackjack
     */
    public boolean estBlackjack(Acteur joueur) {
        return joueur.getMain().getTaille() == 2 && this.valeurMain(joueur) == 21;
    }

    /**
     * Permet de savoir si un joueur a depassé un total de 21 points
     */
    public boolean estBust(Acteur joueur) {
        return this.valeurMain(joueur) > 21;
    }

    /**
     * Permet à un joueur de piocher une carte durant une partie
     */
    public void piocherUneCarte(Acteur joueur) {
        joueur.getMain().ajouterCarteEnDessous(this.main.retirerPremiereCarte());
    }

    /**
     * permet de faire une partie de blackjack entre joueur.
     * Elle va melanger les cartes du paquet avant la distribution des cartes
     * initiales.
     */
    public void initialiserPartie() {
        this.main.melangerCarte();
        this.distribuerCartesInitiales();
    }

    /**
     * LES AUTRES METHODES UTILE AU JEU DE BLACKJACK
     */



    /**
     * Lance une partie de Blackjack entre les joueurs et le croupier.
     * Chaque joueur et le croupier jouent leur tour, puis les résultats sont calculés.
     */
    public void run(){

        for (Joueur joueur : joueurs) {
            if (joueur.detientBlackjack()) {
                continue;
            }

            boolean termine = false;
            while (!termine && !joueur.detientBust()) {

                Action action = null;

                // --- Si joueur humain ---
                if (joueur.getStrategie() instanceof HumaineStrat) {


                } else {
                    // --- Sinon IA ---
                    action = joueur.play(croupier);
                }

                // --- Traitement de l’action ---
                switch (action) {
                    case DEMANDER_UNE_CARTE:
                        System.out.println(joueur.getNom() + "a demander une carte");
                        this.croupier.donnerCarte(joueur, 1);
                        System.out.println(joueur.getScore() + "score de joueur");
                        break;
                    case NE_RIEN_FAIRE:
                        termine = true;
                        break;
                    case ABANDONNER:
                        
                        break;
                    case DOUBLER_SA_MISE:
                        joueur.miser(joueur.getMise());
                        
                        break;

                }

            }
        }
        // --- Tour du croupier ---
        boolean fin = false;
        while (!fin && !croupier.detientBust()) {
            Action act = this.croupier.play(croupier);
            if (act == Action.DEMANDER_UNE_CARTE) {
                this.croupier.choisirUneCarte();
                ;
            } else {
                fin = true;
            }
            
        }

        // --- Résultats finaux ---
       
        calculerResultats();

    }

    /**
     * Calcule les résultats de la partie.
     * Compare les scores des joueurs et du croupier, puis détermine les gagnants et les perdants.
     */
    public void calculerResultats() {
        int valeurCroupier = croupier.getScore();
        if (valeurCroupier > 17
                && valeurCroupier < 21) {
            for (Joueur joueur : joueurs) {
                if (joueur.getScore() < valeurCroupier) {
                    this.run();
                    return;
                }
            }
        }

        for (Joueur joueur : joueurs) {

            int valeurJoueur = joueur.getScore();

            if (joueur.detientBust()) {
                joueur.perdreMise();
                System.out.println(joueur.getNom() +  " a perdu (BUST).");
                
            } else if (croupier.detientBust()) {
                joueur.gagnerMise(2); // le croupier a perdu → le joueur gagne double
                if (joueur.detientBlackjack()) {
                    System.out.println(joueur.getNom() + " à gagner par Blackjack.");
                    

                } else {
                    System.out.println(joueur.getNom() + " à ganger.");
        

                }
            } else if (joueur.detientBlackjack() && !croupier.detientBlackjack()) {
                joueur.gagnerMise(2.5); // Blackjack payé 3:2
                System.out.println(joueur.getNom() + " à gagner par Blackjack");
                

            } else if (valeurJoueur > valeurCroupier) {
                joueur.gagnerMise(2);
                System.out.println(joueur.getNom()+ " à gagner.");
                

            } else if (valeurJoueur == valeurCroupier) {
                joueur.recupererMise(); // égalité → on rend la mise
                System.out.println("Égalité.");
                

            } else {
                this.croupier.gagner(joueur.getMise());
                joueur.perdreMise();
                System.out.println(joueur.getNom() + " perd contre le croupier.");
                

            }
        }
    }

    


}
