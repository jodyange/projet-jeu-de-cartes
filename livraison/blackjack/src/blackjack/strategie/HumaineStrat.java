/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategie;


import java.util.Scanner;

import modele.*;


/**
 * Implémentation de la stratégie pour un joueur humain.
 * Le joueur humain choisit s'il veut tirer une carte ou rester, en fonction de son score.
 * 
 * @author ADEKOYA
 */
public class HumaineStrat implements Strategie {

    Scanner scanner = new Scanner(System.in);


    /**
     * Demande à l'utilisateur quelle action il souhaite effectuer : demander une carte ou ne rien faire.
     * 
     * @param joueur L'acteur humain qui joue
     * @param croupier Le croupier
     * @return L'action choisie par l'utilisateur (demander une carte ou ne rien faire)
     */
    public Action jouer(Acteur joueur, Acteur croupier){
        System.out.println(joueur.getNom() + ", vous avez " + joueur.getScore() + " points. Que voulez-vous faire ?");
        System.out.println("1. Demander une carte");
        System.out.println("2. Rester");

        int choix = scanner.nextInt();
        if (choix == 1) {
            return Action.DEMANDER_UNE_CARTE;
        } else {
            return Action.NE_RIEN_FAIRE;
        }
    }




    

    


}
