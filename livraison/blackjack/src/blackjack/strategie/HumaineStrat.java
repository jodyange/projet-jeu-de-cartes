/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategie;

import java.util.Scanner;

import modele.*;

/**
 * Implémentation de la stratégie pour un joueur humain.
 * Le joueur humain choisit s'il veut tirer une carte ou rester, en fonction de
 * son score.
 * 
 * @author ADEKOYA
 */
public class HumaineStrat implements Strategie {

    Scanner scanner = new Scanner(System.in);

    /**
     * Demande à l'utilisateur quelle action il souhaite effectuer : demander une
     * carte ou ne rien faire.
     * 
     * @param joueur   L'acteur humain qui joue
     * @param croupier Le croupier
     * @return L'action choisie par l'utilisateur (demander une carte ou ne rien
     *         faire)
     */
    public Action jouer(IActeur joueur, MoteurBlackjack moteur) {
        System.out.println(joueur.getNom() + ", vous avez " + joueur.valeurMain() + " points. Que voulez-vous faire ?");
        System.out.println("1) Tirer  2) Rester  3) Doubler  4) Abandonner");
        // System.out.println("2. Rester");

        // int choix = scanner.nextInt();
        int choix = -1;

        while (choix < 1 || choix > 4) {
            System.out.print("> ");
            String input = scanner.nextLine();

            try {
                choix = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("veuillez taper un nombre entre 1 et 4.");
            }
        }
        switch (choix) {
            case 1:
                return Action.DEMANDER_UNE_CARTE;
            case 3:
                return Action.DOUBLER_SA_MISE;

            case 4:
                return Action.ABANDONNER;

            default:
                return Action.NE_RIEN_FAIRE; // si joueur tape 2;
        }

    }

}
