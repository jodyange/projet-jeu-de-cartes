/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

import java.util.ArrayList;
import java.util.List;

import cartes.*;
import cartes.model.*;

import modele.*;
import strategie.CroupierStrat;
import strategie.HumaineStrat;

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

        System.out.println("hello World");
        Carte c1 = new Carte("as", "pique");
        System.out.println("invoqué : " + c1.toString());
        System.out.println("invoqué : " + c1.getHauteur());

        Paquet pioche = FactoryPaquet.createPaquet52Carte();

        Joueur joueur = new Joueur("Humain", new Paquet(), 10, 100, new HumaineStrat());
        Croupier croupier = new Croupier("Croupier", new Paquet(), 0, new CroupierStrat());

        List<Joueur> joueurs = new ArrayList<>();
        joueurs.add(joueur);

        MoteurBlackjack moteur = new MoteurBlackjack(pioche, croupier, joueurs);

        System.out.println("-------Début de la partie-----");
        System.out.println("Mise avant résultat : " + joueur.getMise());

        moteur.runUnTour();

        moteur.calculerResultats();

        System.out.println("Score joueur : " + joueur.valeurMain());
        System.out.println("Argent joueur : " + joueur.getArgent());

        System.out.println("Score croupier : " + croupier.valeurMain());

    }

}
