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

    // private double mise;

    /**
     * Constructeur de la classe Joueur.
     * 
     * @param nom       Le nom du joueur
     * @param main      La main de cartes du joueur
     * @param argent    L'argent du joueur
     * @param strategie La stratégie du joueur
     * @param mise      La mise du joueur
     */
    public Joueur(String nom, Paquet main, double mise, double argent, Strategie strategie) {
        super(nom, main, mise, argent, strategie);
    }

    @Override
    protected Action defaultStrategyPlay(MoteurBlackjack moteur) {
        return Action.NE_RIEN_FAIRE;
    }

    public void setTourTermine(boolean b) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setTourTermine'");
    }

}
