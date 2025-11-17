package command;

import modele.IActeur;
import modele.MoteurBlackjack;
import state.EtatRester;

public class ResterCommand implements Command {

    @Override
    public void execute(MoteurBlackjack moteur, IActeur joueur) {
        //moteur.setEtatTermine(joueur);;
        joueur.setEtat(new EtatRester());
    }

    @Override
    public String name() {
        return "RESTER";
    }
    
}
