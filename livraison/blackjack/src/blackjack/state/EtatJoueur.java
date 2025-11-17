package state;

import command.Command;
import modele.*;

public interface EtatJoueur {
    void jouer(IActeur joueur, MoteurBlackjack moteur);

    boolean peutExecuter(Command action);
}
