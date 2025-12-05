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
    public Action jouer(IActeur joueur, Croupier croupier) {
        return null;

    }

    /**
     * Pour une stratégie humaine, cette méthode est un marqueur et retourne 0.
     * <p>
     * Le montant de la mise réelle est défini par l'utilisateur via l'IHM graphique.
     *
     * @param joueur Le joueur humain.
     * @return Toujours {@code 0f}, car la mise est gérée par l'IHM.
     */
    @Override
    public float miser(Joueur joueur){
        return 0f;
    }

}
