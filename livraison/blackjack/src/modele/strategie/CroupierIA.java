/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele.strategie;


import java.util.List;

import modele.*;


public class CroupierIA implements Strategie {

    @Override
    public void jouer(IJoueur joueur, RegleBlackjack strategieJeu) {
        while (strategieJeu.valeurMain(joueur)> 17) {
            strategieJeu.piocherUneCarte(joueur);
            if(strategieJeu.valeurMain(joueur) >= 17){
                break ;
            }
            
        }
        
         
    }


}
