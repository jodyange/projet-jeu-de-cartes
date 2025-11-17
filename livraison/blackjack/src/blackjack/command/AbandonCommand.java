package command;

import modele.IActeur;
import modele.MoteurBlackjack;

public class AbandonCommand implements Command {

    @Override
    public void execute(MoteurBlackjack moteur, IActeur joueur) {
        joueur.perdreMise();
        //moteur.setEtatTermine(joueur);
    }

    @Override
    public String name() {
        return "ABANDON";
    }

}
