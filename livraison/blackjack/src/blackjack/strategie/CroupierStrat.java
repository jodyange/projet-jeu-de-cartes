/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategie;


//import java.util.List;

import modele.*;

/**
 * Implémentation de la stratégie pour un croupier.
 * Le croupier suit les règles de base : il tire des cartes tant qu'il a moins de 17 points.
 * 
 * @author ADEKOYA
 */
public class CroupierStrat implements Strategie {


    /**
     * Détermine l'action du croupier pendant son tour.
     * Le croupier tire une carte si son score est inférieur à 17, sinon il reste.
     *
     * @param joueur L'acteur (croupier) qui joue
     * @param croupier Le croupier (en l'occurrence, le même acteur que "joueur")
     * @return L'action du croupier (demander une carte ou ne rien faire)
     */
    @Override
    public Action jouer(Acteur joueur, Acteur croupier){
    int score = joueur.getScore();

        // Règle de base
        if (score < 17) {
            return Action.DEMANDER_UNE_CARTE;
        }

        return Action.NE_RIEN_FAIRE;
    }

    
    // public void jouer(IJoueur joueur, RegleBlackjack strategieJeu) {
    //     while (strategieJeu.valeurMain(joueur)< 17) {
    //         strategieJeu.piocherUneCarte(joueur);
    //         if(strategieJeu.valeurMain(joueur) >= 17){
    //             break ;
    //         }
            
    //     }
        
         
    // }
    


}
