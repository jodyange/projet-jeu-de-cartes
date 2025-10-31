/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import cartes.*;

/**
 *
 * @author 21911516
 */


public class RegleBlackjack {
    
    /**
     * comme attribute, une liste de joueur,
     * un paquet (creer à travers la factory methode du paquet)
     */
    
    
    /**
     * Permet de distribuer le nombre de carte de depart aux joueurs
     * dans un jeu de blackjack
     */
    
    public void distribuerCartesInitiales(){};
    
    
    /**
     * Cette methode permet d'extraire la valeur associer à une carte.
     *
     * @param main
     * @return la valeur de la carte.
     */
    private int valeurMain(Paquet main){
        return 0;
    }
    
    /**
     * Permet de savoir si un joueur a fait un blackjack
     */
    public boolean estBlackjack(){
        return false;
    }
    
    /**
     * Permet de savoir si un joueur a depassé un total de 21 points
     */
    public boolean estBust(){
        return false;
    }
    
    /**
     * Permet à un joueur de piocher une carte durant une partie
     */
    public void piocherUneCarte(){}
    
    
    /**
     * permet de faire une partie de blackjack entre joueur.
     * Elle va melanger les cartes du paquet avant la distribution des cartes initiales.
     */
    public void faireUnePartie(){}

    /**
     * LES AUTRES METHODES UTILE AU JEU DE BLACKJACK
     */
}
