/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import cartes.*;
import cartes.model.*;
/**
 *
 * @author 21911516
 */
public class Joueur implements IJoueur {

public Joueur(String string, int i, Paquet paquet) {
        //TODO Auto-generated constructor stub
    }

/**
 * Reste à faire : 
 * 1) ajouter les attributs : nom, mise, gain, main (de type Paquet)
 * 
 * 2) faire le constructeur avec : nom, mise, main
 * Note l'attribut gain peut etre initialisé à 0 (zero) dans le constructeur.
 * 
 * 3) faire les getters et les setters
 * Note : le setter de l'attribut gain est une incrémentation avec la nouveau gain
 */
    

    public String getNom() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public Paquet getMain() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    public double getMise() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    public double getGain() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    
    /**
     * implementation :  comment un joueur joue au blackjack
     * 
     * un exemple basique serait de faire que le joueur pioche une carte.
     */
    public void jouer(RegleBlackjack modeDeJeu) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
}
