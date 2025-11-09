/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import java.util.*;

import cartes.*;
import cartes.model.*;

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
    private List<IJoueur> joueurs;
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

    public List<IJoueur> getJoueurs() {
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
        for (IJoueur joueur : this.joueurs) {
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
    public int valeurMain(IJoueur joueur) {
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
    public boolean estBlackjack(IJoueur joueur) {
        return joueur.getMain().getTaille() == 2 && this.valeurMain(joueur) == 21;
    }

    /**
     * Permet de savoir si un joueur a depassé un total de 21 points
     */
    public boolean estBust(IJoueur joueur) {
        return this.valeurMain(joueur) > 21;
    }

    /**
     * Permet à un joueur de piocher une carte durant une partie
     */
    public void piocherUneCarte(IJoueur joueur) {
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
}
