package controleur;

import modele.RegleBlackjack;
import vue.VueConsoleBlackjack;

public class ControleurBlackjack {
    private RegleBlackjack regle;
    private VueConsoleBlackjack vue;

    public ControleurBlackjack(RegleBlackjack regle) {
        this.regle = regle;
        this.vue = new VueConsoleBlackjack();
    }

    /**
     * Permet de faire une partie de Blackjack entre Croupier et Joueur
     */
    public void jouerPartie() {
    }

}
