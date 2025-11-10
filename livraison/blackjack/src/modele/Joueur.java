/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * La classe Joueur représente un joueur dans un jeu de BlackJack
 */
package modele;

import cartes.*;

/**
 * @author Zakiath TOUKOUROU
 */
public class Joueur implements IJoueur {
    private String nom;
    private Paquet main;
    private double mise;
    private double gain;
    
    /**
     * Le constructeur de la classe Joueur instancie un joueur complet avec le nom du joueur, sa main, sa mise et son gain
     */
    public Joueur(String nom, Paquet main, double mise, double gain){
        this.nom = nom;
        this.main = main;
        this.mise = mise;
        this.gain = gain;
    }
        
    /**
     * getNom() retourne le nom du joueur
     */
    public String getNom() {
        return this.nom;
    }

    /**
     * getMain() retourne le paquet de cartes du joueur
     */
    public Paquet getMain() {
        return this.main; 
    }

    /**
     * getMise() retourne la mise du joueur
     */
    public double getMise() {
        return this.mise; 
    }

/**
 * getGain() retourne le gain du
 */
    public double getGain() {
        return this.gain;
    }

    
    /**
     * jouer() définit comment un joueur joue au blackjack
     */
    @Override
    public void jouer(RegleBlackjack modeDeJeu) {
        Scanner scanner = new Scanner(System.in);
        boolean continuer = true;
        while (continuer && modeDeJeu.valeurMain(this) < 21) {
            // System.out.println(getNom() + ", votre main: " + getMain().getListeCartes() +
            //                 ". Total: " + modeDeJeu.valeurMain(this));
            System.out.print("Voulez-vous piocher une carte (Oui/Non)? ");
            String choix = scanner.nextLine();
            if (choix.equalsIgnoreCase("Oui")) {
                getMain().ajouterCarteAuDessus(modeDeJeu.getMain().retirerPremiereCarte());
            } else {
                continuer = false;
            }
        }
        System.out.println(getNom() + " s'arrête avec " + modeDeJeu.valeurMain(this) + " points.");
    }

    
}
