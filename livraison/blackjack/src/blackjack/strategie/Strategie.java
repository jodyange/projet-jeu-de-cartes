/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategie;

import modele.*;

/**
 * Interface représentant une stratégie de jeu dans le Blackjack.
 * Chaque stratégie détermine l'action d'un acteur (joueur ou croupier) pendant
 * son tour.
 * 
 * @author ADEKOYA
 */
public interface Strategie {

    /**
     * Détermine l'action à prendre par un acteur (joueur ou croupier) pendant son
     * tour.
     * 
     * @param joueur   L'acteur qui joue (peut être un joueur ou un croupier)
     * @param croupier Le croupier, utilisé pour certaines décisions de jeu
     * @return L'action choisie par l'acteur (tirer une carte, rester, etc.)
     */
    public Action jouer(IActeur joueur, MoteurBlackjack moteur);

}
