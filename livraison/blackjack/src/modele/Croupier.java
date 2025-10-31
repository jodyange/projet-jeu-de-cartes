/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import cartes.Paquet;
import modele.strategie.*;

/**
 *
 * @author 21911516
 */
public class Croupier implements IJoueur {
    
    /**
     * besoin d'un paquet, sa strategie de jeu,...
     *
     */
    
    private AbstractStrategieIA strategieCroupier; // le client du pattern strategy
    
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
     * implementation :  comment un croupier (IA) joue au blackjack en fonction de 
     * la strategie (au choix ) 
     */
    public void jouer(RegleBlackjack modeDeJeu) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
}
