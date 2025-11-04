/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modele.strategie;


import modele.*;

/**
 *
 * @author 21911516
 */
public class IAStrategieAgressive extends AbstractStrategieIA {

    public IAStrategieAgressive() {
    }    
    

     /**
     * implemente une strategie agressive de jeu de l'IA
     * @param strategieJeu
     */

    @Override
    public void jouerStrategie(IJoueur joueur, RegleBlackjack strategieJeu) {
        //throw new UnsupportedOperationException("Not supported yet.");
        while(strategieJeu.valeurMain(joueur)<19){
            strategieJeu.piocherUneCarte(joueur);
            if(strategieJeu.estBust(joueur)) break;
        }        
    }


}
