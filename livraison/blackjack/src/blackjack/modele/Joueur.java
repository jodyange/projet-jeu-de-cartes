/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * La classe Joueur représente un joueur dans un jeu de BlackJack
 * Un joueur a de l'argent, une main, et une mise. Il peut miser, gagner et perdre de l'argent.
 * La classe hérite de Acteur et ajoute des fonctionnalités spécifiques aux joueurs.
 * 
 */
package modele;

import cartes.model.*;
import strategie.Strategie;

/**
 * @author Zakiath TOUKOUROU
 */
public class Joueur extends AbstractActeur{

    private double mise;

    /**
     * Indicateur pour savoir si le joueur a choisi d'abandonner la main ("Surrender").
     */
    private boolean abandon;

   
    /**
     * Construit un nouveau Joueur.
     *
     * @param nom Le nom du joueur.
     * @param main Le paquet de cartes représentant la main du joueur.
     * @param strategie La {@link Strategie} de jeu de ce joueur.
     * @param mise La mise en cours du joueur.
     * @param argent L'argent totale du joueur.
     */
    public Joueur(String nom, Paquet main, Strategie strategie, double mise, double argent) {
        super(nom, main, argent, strategie);
        this.mise = mise;
        this.abandon = false;
    }

    @Override
    protected Action defaultStrategyPlay(Croupier croupier) {
        return Action.NE_RIEN_FAIRE;
    }

    

    public void setTourTermine(boolean b) {
        throw new UnsupportedOperationException("Unimplemented method 'setTourTermine'");
    }

    public boolean miser(double somme) {
        if (this.argent >= somme) {
            this.mise = somme;
            this.argent -= somme;
        } else {
            return false;
        }
        return true;
    }


    public double getMise() {
        return mise;
    }

    public void setMise(double mise) {
        this.mise = mise;
    }

    public void gagner(double somme) {
        if (somme <= 0) {
            return;
        }
        this.gain += somme;
        this.argent += somme;
        this.mise = 0;
    }

   
    public void perdreMise() {
        this.mise = 0;
    }

    
    public boolean doubleMise() {
        if (argent >= mise) {
            argent -= mise;
            mise = mise * 2;
            return true;
        }
        return false;
    }

    /**
     * Gère le paiement d'un gain. Ajoute le montant de la mise multiplié
     * par le multiplicateur au solde du joueur, puis réinitialise la mise.
     *
     * @param multiplicateur Le facteur par lequel la mise est multipliée (ex: 2.0 pour un gain normal).
     */
    public void gagnerMise(double multiplicateur) {
        double somme = this.getMise() * multiplicateur;
        this.argent += somme;
    }

    public void recupererMise() {
        this.gagner(this.getMise());
    }


    /**
     * Retourne le nombre de cartes actuellement dans la main du joueur.
     *
     * @return La taille de la main.
     */
    public int getNbCarte(){
        return this.main.getTaille();
    }


    /**
     * Vérifie si le joueur a abandonné la main.
     *
     * @return {@code true} si le joueur a abandonné, {@code false} sinon.
     */
    public boolean getAbandon(){
            return this.abandon;
    }
    
    /**
     * Définit l'état d'abandon du joueur pour la main en cours.
     *
     * @param abandon L'état d'abandon à définir.
     */
    public void setAbandon(boolean abandon){
        this.abandon = abandon;
    }

}
