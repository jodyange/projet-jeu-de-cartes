package state;

import command.Command;
import modele.IActeur;
import modele.MoteurBlackjack;

public class EtatBust implements EtatJoueur {

    @Override
    public void jouer(IActeur joueur, MoteurBlackjack moteur) {
        joueur.perdreMise();
    }

    @Override
    public boolean peutExecuter(Command action) {

        return false;
    }

}
