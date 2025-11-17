package command;

import modele.IActeur;
import modele.MoteurBlackjack;

public class DoublerCommand implements Command {

    @Override
    public void execute(MoteurBlackjack moteur, IActeur joueur) {
        // moteur.doublerMiseJoueur(joueur);
        // moteur.piocherUneCarte(joueur);
        // moteur.setEtatTermine(joueur);
        if (joueur.doubleMise()) {
            moteur.piocherUneCarte(joueur);
        }
    }

    @Override
    public String name() {
        return "DOUBLER";
    }

}
