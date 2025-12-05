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

            Croupier croupier = new Croupier("Alex", pioche);
            Joueur j1 = new Joueur("Alice", mainJ1, new HumaineStrat(), new Argent(0f), new Argent(10000f));
            Joueur j3 = new Joueur("Humain",  new Paquet(), new HumaineStrat(), new Argent(0f), new Argent(10000f));

            // Joueur j2 = new Joueur("Bob", mainJ2, 1000, 10000, new JoueurIAStrat());

            ArrayList<Joueur> joueurs = new ArrayList<>();
            joueurs.add(j3);
            //joueurs.add(j1);

            try{
                MoteurBlackjack blackjack = new MoteurBlackjack(croupier, joueurs);

                BlackjackGUI gui = new BlackjackGUI(blackjack);
                gui.setVisible(true);
            }catch(Exception e) {
                System.out.println("Erreur lors de la création du jeu de Blackjack : " + e.getMessage());
                return;
            }
        });
    }
}
