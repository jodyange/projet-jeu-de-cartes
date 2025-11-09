/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package blackjack;

import cartes.*;
import cartes.model.*;
import controleur.ControleurBlackjack;
import modele.Croupier;
import modele.Joueur;
import modele.RegleBlackjack;
/**
 *
 * @author 21911516
 */
public class MainClass {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        System.out.println("hello World");
        Carte c1 = new Carte("as","pique");
        System.out.println("invoqué : "+c1.toString());
        System.out.println("invoqué : "+c1.getHauteur());

        Paquet pioche = FactoryPaquet.createPaquet52Carte();  // paquet principal
        Joueur j = new Joueur("Joueur", 100, new Paquet());   // main vide
        Croupier c = new Croupier(null, "Croupier", 0, new Paquet()); // main vide

        RegleBlackjack regle = new RegleBlackjack(j, c, pioche);
        ControleurBlackjack ctrl = new ControleurBlackjack(regle);
        ctrl.jouerPartie();   

        
    }
    
}
