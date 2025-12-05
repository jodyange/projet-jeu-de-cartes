/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package strategie;

import modele.*;

/**
 * Implémentation de la stratégie pour un joueur IA.
 * Cette stratégie choisit de demander une carte si le score du joueur est
 * inférieur ou égal à 18.
 * 
 * @author ADEKOYA
 */
public class JoueurIAStrat implements Strategie {

    /**
     * implemente une strategie de jeu de l'IA
     * Si le score du joueur est inférieur ou égal à 18, il demande une carte, sinon
     * il ne fait rien.
     *
     * @param joueur   L'acteur qui joue (le joueur IA)
     * @param croupier Le croupier, utilisé pour certaines décisions de jeu
     * @return L'action à effectuer (demander une carte ou ne rien faire)
     */

    @Override
    public Action jouer(IActeur joueur, Croupier croupier) {

        if (croupier == null) {
            // Par sécurité : stratégie simplifiée
            return joueur.getScore() < 17 ? Action.DEMANDER_UNE_CARTE : Action.NE_RIEN_FAIRE;
        }

        int scoreJoueur = joueur.getScore();
        // Récupère la valeur de la carte visible du Croupier (la première carte)
        int carteCroupier = croupier.getMain().getListeCartes().get(0).getValeurs().get(0);
        boolean soft = joueur.detientSoft();


        // --- Si le joueur est déjà bust ou a un blackjack ---
        if (joueur.estBust() || joueur.estBlackjack()) {
            return Action.NE_RIEN_FAIRE;
        }

        // --- Décision principale : stratégie du Blackjack ---
        if (joueur.detientSoft()) {
            // Mains "soft" (avec As compté comme 11)
            if (scoreJoueur <= 17) {
                return Action.DEMANDER_UNE_CARTE;
            } else {
                return Action.NE_RIEN_FAIRE;
            }
        } else {
            // Mains "hard"
            if (scoreJoueur <= 11) {
                return Action.DEMANDER_UNE_CARTE;
            }

            // Si main très faible contre croupier fort, possibilité d'abandonner
            if (scoreJoueur == 12 && carteCroupier >= 7) {
                return Math.random() < 0.5 ? Action.ABANDONNER : Action.DEMANDER_UNE_CARTE;
            }

            // Si main 13–16
            if (scoreJoueur >= 13 && scoreJoueur <= 16) {
                if (carteCroupier >= 7) {
                    // Le croupier est fort → tirer, parfois abandonner
                    if (Math.random() < 0.2) return Action.ABANDONNER;
                    return Action.DEMANDER_UNE_CARTE;
                } else {
                    return Action.NE_RIEN_FAIRE;
                }
            }

            // 17 ou plus → rester
            if (scoreJoueur >= 17) {
                return Action.NE_RIEN_FAIRE;
            }
        }

        // Sécurité (ne devrait pas arriver)
        return Action.NE_RIEN_FAIRE;
    }

    /**
     * Détermine le montant que l'IA doit miser.
     * <p>
     * L'IA utilise une stratégie de mise très simple : miser 1/4 de son argent total.
     *
     * @param joueur Le {@link Joueur} pour lequel la mise est calculée.
     * @return Le montant de la mise (1/4 de la bankroll du joueur).
     */
    public float miser(Joueur joueur){
        return joueur.getArgent().getMontant()/4;
    }

}
