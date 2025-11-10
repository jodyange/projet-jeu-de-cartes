/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele.strategie;


import modele.*;


public class JoueurIA implements Strategie{
 

    
    /**
     * implemente une strategie defensive de jeu de l'IA
     * @param strategieJeu
     */
    
    @Override
    public void jouer(IJoueur joueur, RegleBlackjack strategieJeu) {
        while (strategieJeu.valeurMain(joueur)<= 19) {
            strategieJeu.piocherUneCarte(joueur);
            if(strategieJeu.estBust(joueur)){
                break ;
            }
            
        }
        
        throw new UnsupportedOperationException("Not supported yet."); 
    }
    

}
