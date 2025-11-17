package state;

import command.AbandonCommand;
import command.Command;
import command.DoublerCommand;
import command.ResterCommand;
import command.TirerCommand;
import modele.IActeur;
import modele.*;

public class EtatNormal implements EtatJoueur {

    @Override
    public void jouer(IActeur joueur, MoteurBlackjack moteur) {
        Action actionChoisie = joueur.play(moteur);
        Command cmd = null;
        switch (actionChoisie) {
            case DEMANDER_UNE_CARTE:
                cmd = new TirerCommand();
                break;
            case NE_RIEN_FAIRE:
                cmd = new ResterCommand();
                break;

            case DOUBLER_SA_MISE:
                cmd = new DoublerCommand();
                break;
            case ABANDONNER:
                cmd = new AbandonCommand();
                break;
            default:
                break;
        }
        if(this.peutExecuter(cmd)){
            cmd.execute(moteur, joueur);
        }

        //transitions d'etat
        if(moteur.estBust(joueur)){
            joueur.setEtat(new EtatBust());
        }else if(moteur.estBlackjack(joueur)){
            joueur.setEtat(new EtatBlackjack());
        }
    }

    @Override
    public boolean peutExecuter(Command action) {
        return true;
    }

}
