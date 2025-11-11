package modele;

import cartes.model.Carte;
import cartes.model.Paquet;
import strategie.Strategie;

/**
 * Classe abstraite représentant un acteur du jeu (Joueur, Croupier).
 * Chaque acteur a une main, un score, de l'argent, et une stratégie de jeu.
 * Cette classe fournit des méthodes pour gérer les cartes, calculer le score, et interagir avec la stratégie du joueur.
 * 
 * @author ADEKOYA
 */


public abstract class Acteur {

    protected String nom;
    protected Paquet main;
    protected double argent;       // Montant d'argent de l'acteur
    protected int score;               // Score de l'acteur basé sur sa main
    protected Strategie strategie;     // Stratégie de jeu de l'acteur

    

    /**
     * Constructeur de la classe Acteur.
     * @param nom Le nom de l'acteur
     * @param main La main de cartes de l'acteur
     * @param argent L'argent disponible de l'acteur
     * @param strategie La stratégie de jeu de l'acteur
     */

    public Acteur(String nom, Paquet main, double argent, Strategie strategie) {
        this.nom = nom;
        this.main = main;
        this.argent = argent;
        this.score = 0;
        this.strategie = strategie;
    }


    /**
     * Permet à l'acteur de recevoir une carte et met à jour son score.
     * @param c La carte à ajouter à la main de l'acteur
     */
    public void recevoirCarte(Carte c) {
        main.ajouterCarteAuDessus(c);
        this.score = valeurMain(this);
    }


    /**
     * Calcule la valeur totale de la main de l'acteur selon les règles du Blackjack.
     * @param joueur L'acteur dont la main doit être évaluée
     * @return La valeur totale de la main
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


    /**
     * Calcule la valeur d'une carte selon les règles du Blackjack.
     * @param c La carte à évaluer
     * @return La valeur de la carte
     */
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



    public String getNom() {
        return nom;
    }
    public Paquet getMain() {
        return main;
    }
    public double getArgent() {
        return argent;
    }
    public int getScore() {
        return score;
    }
    public Strategie getStrategie() {
        return strategie;
    }


    /**
     * Permet à l'acteur de jouer son tour selon sa stratégie.
     * @param croupier Le croupier de la partie
     * @return L'action choisie par l'acteur
     */
    public Action play(Acteur croupier){
        return this.strategie.jouer(this, croupier);
    }


    public boolean detientBlackjack() {
        return this.main.getTaille() == 2 && this.score == 21;
    }

    public boolean detientBust() {
        return this.score > 21;
    }

    public void gagner(double somme) {
        this.argent += somme;
    }
}
