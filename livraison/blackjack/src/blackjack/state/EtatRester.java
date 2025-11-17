package state;

import command.Command;
import modele.IActeur;
import modele.MoteurBlackjack;

public class EtatRester implements EtatJoueur {

    @Override
    public void jouer(IActeur joueur, MoteurBlackjack moteur) {
    }

    @Override
    public boolean peutExecuter(Command action) {
        return false;
    }
    
}
