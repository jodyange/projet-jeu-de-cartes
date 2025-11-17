package command;

import modele.IActeur;
import modele.MoteurBlackjack;

public class TirerCommand implements Command {

    @Override
    public void execute(MoteurBlackjack moteur, IActeur joueur) {
        moteur.piocherUneCarte(joueur);
    }

    @Override
    public String name() {
        return "TIRER";
    }

}
