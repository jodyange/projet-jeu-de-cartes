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
 * @author 22310270
 */
public class Croupier implements IJoueur {

    /**
     * Reste à faire :
     * 1) ajouter les attributs : nom, mise, gain, main (de type Paquet) #FAIT
     * 
     * 2) faire le constructeur avec : nom, mise, main, strategieCroupier (de type
     * AbstractStrategieIA) #FAIT
     * Note l'attribut gain peut etre initialisé à 0 (zero) dans le constructeur. #FAIT j'ai mis 0.0 plutot(double)
     * 
     * 3) faire les getters et les setters #FAIT
     * 
     * Note : le setter de l'attribut gain est une incrémentation avec la nouveau
     * gain #FAIT
     * 
     *
     */

    private String nom;
    private Paquet main;
    private double mise;
    private double gain;
    private AbstractStrategieIA strategieCroupier; // le client du pattern strategy

    /**
     * !!! JAVADOC à faire pour chaque méthose !!!!
     * 
     * Constructeur de la classe
     * @param nom le nom donné au croupier
     * @param main la piocha dans la main du croupier
     * @param mise le somme d'argent misée
     * @param strategieCroupier la stratégier que le croupier implémente
     */
    public Croupier(String nom, Paquet main, double mise, AbstractStrategieIA strategieCroupier) {
        this.nom = nom;
        this.main = main;
        this.mise = mise;
        this.gain = 0.0;
        this.strategieCroupier = strategieCroupier;
    }

     @Override
    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    @Override
    public Paquet getMain() {
        return main;
    }

    public void setMain(Paquet main) {
        this.main = main;
    }

    @Override
    public double getMise() {
        return mise;
    }

    public void setMise(double mise) {
        this.mise = mise;
    }

    @Override
    public double getGain() {
        return gain;
    }

    public void setGain(double gain){
        this.gain = this.gain + gain;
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
