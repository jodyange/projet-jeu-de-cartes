package vue;

import java.util.Scanner;

import modele.IJoueur;
import modele.RegleBlackjack;

public class VueConsoleBlackjack {

    Scanner scan = new Scanner(System.in);

    /**
     * Permet d'afficher les cartes du joueur.
     * 
     * @param joueur
     * @param regle
     */
    public void afficherMain(IJoueur joueur, RegleBlackjack regle) {
    }

    /**
     * Demande au joueur quelle LETTRE TAPER pour Tirer un carte ou Rester
     * 
     * @return
     */
    public String demanderAction() {
        return "";
    }

    /**
     * Permet de comparer les resultats du joueur et le croupier,
     * savoir qui a gagner la partie.
     * 
     * @param joueur
     * @param croupier
     * @param regle
     * 
     * 
     */
    public void afficherResultat(IJoueur joueur, IJoueur croupier, RegleBlackjack regle) {
    }
}
