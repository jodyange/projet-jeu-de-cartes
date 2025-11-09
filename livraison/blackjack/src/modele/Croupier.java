/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele;

import cartes.*;
import cartes.model.*;
import modele.strategie.*;

/**
 *
 * @author 21911516
 */
public class Croupier implements IJoueur {

    /**
     * Reste à faire :
     * 1) ajouter les attributs : nom, mise, gain, main (de type Paquet)
     * 
     * 2) faire le constructeur avec : nom, mise, main, strategieCroupier (de type
     * AbstractStrategieIA)
     * Note l'attribut gain peut etre initialisé à 0 (zero) dans le constructeur.
     * 
     * 3) faire les getters et les setters
     * 
     * Note : le setter de l'attribut gain est une incrémentation avec la nouveau
     * gain
     * 
     *
     */

    private AbstractStrategieIA strategieCroupier; // le client du pattern strategy

    public Croupier(Object object, String string, int i, Paquet paquet) {
        // TODO Auto-generated constructor stub
    }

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

    public AbstractStrategieIA getStrategieCroupier() {
        return strategieCroupier;
    }

    /**
     * implementation : comment un croupier (IA) joue au blackjack en fonction de
     * la strategie (au choix )
     * 
     * Note : cette methode est déjà ok.
     */
    public void jouer(RegleBlackjack modeDeJeu) {
        // throw new UnsupportedOperationException("Not supported yet.");
        if (this.strategieCroupier == null) {

            IAStrategieAgressive iaAgressive = new IAStrategieAgressive();
            iaAgressive.jouerStrategie(this, modeDeJeu);
        } else {
            this.strategieCroupier.jouerStrategie(this, modeDeJeu);
        }

    }

}
