/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import cartes.model.*;
import strategie.*;

/**
 * Représente le croupier dans le jeu de Blackjack.
 * Le croupier gère le mélange des cartes, la distribution et le choix de cartes
 * selon les règles du jeu.
 * 
 * 
 * @author 22310270
 */
public class Croupier extends AbstractActeur {

    private Paquet pocheVisible;
    private Paquet pocheCache;

    /**
     * Constructeur de la classe Croupier.
     * 
     * @param nom        Le nom du croupier
     * @param pochecache Le paquet caché du croupier
     */
    public Croupier(String nom, Paquet main, double argent, Strategie strategie, Paquet pochecache) {
        super(nom, main, 0, argent, strategie);
        this.pocheCache = pochecache;
        this.pocheVisible = new Paquet();
    }

    @Override
    protected Action defaultStrategyPlay(MoteurBlackjack moteur) {
        // regle basique du croupier : tirer si < 17, sinon rester
        int valeur = this.valeurMain();
        if (valeur < 17)
            return Action.DEMANDER_UNE_CARTE;
        return Action.NE_RIEN_FAIRE;
    }

    public Paquet getPocheVisible() {
        return this.pocheVisible;
    }

    public Paquet getPocheCachee() {
        return this.pocheCache;
    }

}
