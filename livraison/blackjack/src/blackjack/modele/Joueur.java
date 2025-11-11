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
public class Joueur extends Acteur {
    
    private double mise;


    /**
     * Constructeur de la classe Joueur.
     * @param nom Le nom du joueur
     * @param main La main de cartes du joueur
     * @param argent L'argent du joueur
     * @param strategie La stratégie du joueur
     * @param mise La mise du joueur
     */
    public Joueur(String nom, Paquet main, double argent,Strategie strategie, double mise) {
        super(nom, main, argent, strategie);
        this.mise = mise;
    }  

    

    /**
     * Retourne la mise actuelle du joueur.
     * @return La mise du joueur
     */
    public double getMise() {
        return this.mise; 
    }

    /**
     * Lorsque le joueur gagne, son argent augmente et la mise est réinitialisée.
     * @param somme Le montant gagné
     */
    public void gagner(double somme) {
        super.gagner(somme);
        this.mise = 0;
    }


    /**
     * Le joueur perd sa mise (mise réinitialisée à 0).
     */
    public void perdreMise() {
        this.mise= 0;
    }


    /**
     * Permet au joueur de miser une certaine somme.
     * @param somme Le montant à miser
     * @return true si la mise est réussie, false si le joueur n'a pas assez d'argent
     */
    public boolean miser(double somme) {
        if (somme > 0 && this.argent >= somme) {
            this.mise += somme;
            this.argent -= somme;
            return true;
        }
        return false;
    }


    /**
     * Permet au joueur de gagner de l'argent en fonction de la mise et d'un multiplicateur.
     * @param multiplicateur Le multiplicateur appliqué à la mise
     */
    public void gagnerMise(double multiplicateur) {
        this.argent += this.mise * multiplicateur;
        this.mise = 0;
    }


    /**
     * Permet au joueur de récupérer sa mise.
     */
    public void recupererMise() {
        this.argent += this.mise;
        this.mise = 0;
    }


    
   

    
}
