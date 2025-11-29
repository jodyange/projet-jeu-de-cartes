package vue;


import javax.swing.*;
import java.util.ArrayList;

import modele.*;
import strategie.CroupierStrat;
import strategie.HumaineStrat;
import strategie.JoueurIAStrat;
import strategie.Strategie;
import cartes.model.*;

public class TestBlackjackGUI {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Simulation du modèle
            Paquet pioche = FactoryPaquet.createPaquet52Carte();
            Paquet main = new Paquet();
            for (int i = 1; i <= 2; i++) {
                Carte c = new Carte("4","Pique♠");
                main.ajouterCarteEnDessous(c);
            }

            Croupier croupier = new Croupier("Croupier",main, 0, new CroupierStrat(), new Paquet());
            Joueur j1 = new Joueur("Alice",main, 1000, 10000, new HumaineStrat());
            Joueur j2 = new Joueur("Bob",main,1000, 10000, new JoueurIAStrat());

            ArrayList<Joueur> joueurs = new ArrayList<>();
            joueurs.add(j1);
            joueurs.add(j2);

            //Paquet p = FactoryPaquet.createPaquet52Carte();
            MoteurBlackjack blackjack = new MoteurBlackjack(main, croupier, joueurs);

            // Création de la fenêtre
            BlackjackGUI gui = new BlackjackGUI(blackjack);

            gui.setVisible(true);
        });
    }
}
