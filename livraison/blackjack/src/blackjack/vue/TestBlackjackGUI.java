package vue;

import javax.swing.*;
import java.util.ArrayList;

import modele.*;
import strategie.CroupierStrat;
import strategie.HumaineStrat;
import strategie.JoueurIAStrat;
import strategie.Strategie;
import cartes.model.*;
import controleur.ControleurBlackjack;

public class TestBlackjackGUI {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Paquet pioche = FactoryPaquet.createPaquet52Carte();

            Paquet mainCroupier = new Paquet();
            Paquet mainJ1 = new Paquet();
            Paquet mainJ2 = new Paquet();

            Croupier croupier = new Croupier("Croupier", mainCroupier, 0, new CroupierStrat(), pioche);
            Joueur j1 = new Joueur("Alice", mainJ1, 1000, 10000, new HumaineStrat());
            Joueur j3 = new Joueur("Humain",  new Paquet(), 0, 10000, null);

            // Joueur j2 = new Joueur("Bob", mainJ2, 1000, 10000, new JoueurIAStrat());

            ArrayList<Joueur> joueurs = new ArrayList<>();
            joueurs.add(j3);
            // joueurs.add(j2);

            MoteurBlackjack blackjack = new MoteurBlackjack(pioche, croupier, joueurs);

            BlackjackGUI gui = new BlackjackGUI(blackjack);
            ControleurBlackjack ctrl = new ControleurBlackjack(blackjack, gui);
            gui.setVisible(true);

            gui.setVisible(true);
        });
    }
}
