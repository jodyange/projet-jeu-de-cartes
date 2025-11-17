package command;


import modele.*;

public interface Command {
    void execute(MoteurBlackjack moteur, IActeur joueur);

    String name();
}
