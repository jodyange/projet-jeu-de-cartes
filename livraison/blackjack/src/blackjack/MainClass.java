/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import java.util.ArrayList;
import java.util.List;

import cartes.*;
import cartes.model.*;
//import controleur.BlackjackControleur;
import modele.*;
import strategie.CroupierStrat;
import strategie.HumaineStrat;
import strategie.JoueurIAStrat;
import vue.BlackjackGUI;

//import modele.RegleBlackjack;
/**
 *
 * @author 21911516
 */
public class MainClass {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Paquet piocheCache = FactoryPaquet.createPaquet52Carte();



        Croupier croupier = new Croupier("Alex", piocheCache);

        Joueur j1 = new Joueur("Me", new Paquet(), new HumaineStrat(), new Argent(0f), new Argent(10000f));
        //Joueur j2 = new Joueur("IA", new Paquet(), new JoueurIAStrat(), new Argent(0f), new Argent(10000f));

        ArrayList<Joueur> joueurs = new ArrayList<Joueur>();
        joueurs.add(j1);
        //joueurs.add(j2);

        try {
        MoteurBlackjack blackjack = new MoteurBlackjack(croupier, joueurs);
        BlackjackGUI blackjackGUI = new BlackjackGUI(blackjack);
        blackjackGUI.setVisible(true);
        } catch (Exception e) {
        System.out.println("Erreur lors de la création du jeu de Blackjack : " + e.getMessage());
        return;
        }

    }

}
