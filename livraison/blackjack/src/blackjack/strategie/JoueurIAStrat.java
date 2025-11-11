/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategie;



import modele.*;

/**
 * Implémentation de la stratégie pour un joueur IA.
 * Cette stratégie choisit de demander une carte si le score du joueur est inférieur ou égal à 18.
 * 
 * @author ADEKOYA
 */
public class JoueurIAStrat implements Strategie{
 

    
    /**
     * implemente une strategie  de jeu de l'IA
     * Si le score du joueur est inférieur ou égal à 18, il demande une carte, sinon il ne fait rien.
     *
     * @param joueur L'acteur qui joue (le joueur IA)
     * @param croupier Le croupier, utilisé pour certaines décisions de jeu
     * @return L'action à effectuer (demander une carte ou ne rien faire)
     */
    
    @Override
    public Action jouer(Acteur joueur, Acteur croupier){

        int scoreJoueur = joueur.getScore();

        if (scoreJoueur <= 18) {
            return Action.DEMANDER_UNE_CARTE;
        }else{
            return Action.NE_RIEN_FAIRE;
        }


        

    }

    

}
