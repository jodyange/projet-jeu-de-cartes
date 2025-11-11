/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import cartes.model.*;
import strategie.*;

/**
 * Représente le croupier dans le jeu de Blackjack.
 * Le croupier gère le mélange des cartes, la distribution et le choix de cartes selon les règles du jeu.
 * 
 * 
 * @author 22310270
 */
public class Croupier extends Acteur {



    private Paquet pocheVisible;
    private Paquet pocheCache; 

    /**
     * Constructeur de la classe Croupier.
     * @param nom Le nom du croupier
     * @param pochecache Le paquet caché du croupier
     */
    public Croupier(String nom, Paquet pochecache, double argent) {
        super(nom, new Paquet(), argent, new CroupierStrat());
        this.pocheCache = pochecache;
        this.pocheVisible = new Paquet();
    }


    /**
     * Mélange le paquet caché du croupier.
     */
    public void melangerPaquet() {
        this.pocheCache.melangerCarte();
    }


    /**
     * Le croupier choisit une carte et met à jour son score.
     */
    public void choisirUneCarte() {
        try {
            Carte c = this.pocheCache.retirerPremiereCarte();
            this.main.ajouterCarteAuDessus(c);
            if (c.getValeurs().size() > 1) {
                if (this.score + 11 > 17) {
                    this.score++;
                } else {
                    this.score += 11;
                }
            } else {
                this.score += (int) c.getValeurs().get(0);
            }
            Thread.sleep(2000);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }


    /**
     * Met une carte dans le paquet visible du croupier.
     * @param carte La carte à ajouter
     */
    public void mettreDansPocheVisible(Carte carte) {
        this.pocheVisible.ajouterCarteAuDessus(carte);
    }

    public Paquet getPocheVisible() {
        return this.pocheVisible;
    }

    public Paquet getPocheCachee() {
        return this.pocheCache;
    }


    /**
     * Retourne le score du croupier.
     * @return Le score du croupier
     */
    public int getScore() {
        return this.score;
    }


    /**
     * Le croupier donne un certain nombre de cartes à un joueur.
     * @param joueur Le joueur à qui les cartes sont données
     * @param nb Le nombre de cartes à distribuer
     */
    public void donnerCarte(Joueur joueur, int nb)  {
        try {
            for (int i = 0; i < nb; i++) {
                Carte c = this.pocheCache.retirerPremiereCarte();
                if (c == null) {
                    
                }
                joueur.recevoirCarte(c);
                Thread.sleep(1000);
            }

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    

    /**
     * Change la stratégie du joueur pendant le jeu.
     * 
     * @param nouvelleStrategie La nouvelle stratégie à appliquer
     */
    public void changerStrategie(Strategie nouvelleStrategie) {
        this.strategie = nouvelleStrategie;
    }
    

    

    /**
     * implementation : comment un croupier (IA) joue au blackjack en fonction de
     * la strategie (au choix )
     * 
     * Note : cette methode est déjà ok.
     */
    // public void jouer(RegleBlackjack modeDeJeu) {
    //     // throw new UnsupportedOperationException("Not supported yet.");
    //     if (this.strategieCroupier == null) {
    //         Strategie c = new CroupierStrat();
    //         c.jouer(this, modeDeJeu);
    //     } else {
    //         this.strategieCroupier.jouer(this, modeDeJeu);
    //     }

    // }

}
