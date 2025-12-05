package modele;

import cartes.model.Carte;
import cartes.model.Paquet;
import cartes.utils.AbstractModeleEcoutable;
import strategie.Strategie;


/**
* Classe abstraite représentant un acteur du jeu (Joueur, Croupier).
* Chaque acteur a une main, un score, de l'argent, et une stratégie de jeu.
* Cette classe fournit des méthodes pour gérer les cartes, calculer le score,
    et interagir avec la stratégie du joueur.
*
* @author ADEKOYA
*/

public abstract class AbstractActeur extends AbstractModeleEcoutable implements IActeur {

    protected String nom;
    protected Paquet main;
    protected Argent argent;
    protected Strategie strategie;
    protected int score;


    public AbstractActeur(String nom, Paquet main, Argent argent, Strategie strategie) {

        this.nom = nom;
        this.main = main;
        this.argent = argent;
        this.strategie = strategie;
        this.score = 0;
    }

    @Override
    public String getNom() {
        return nom;
    }

    @Override
    public Paquet getMain() {
        return main;
    }


    @Override
    public Argent getArgent() {
        return argent;
    }

    public int getScore() {
        return this.score;
    }

    /**
     * Ajoute une somme d'argent aux avoirs de l'acteur (utilisé pour un gain).
     *
     * @param somme Le montant à ajouter.
     */

    public void gagner(float somme) {
        this.argent.ajoutSomme(somme);
    }

    

    @Override
    public Action play(Croupier croupier) {
        if (strategie != null) {
            return strategie.jouer(this, croupier);
        }
        // croupier ou humain
        return defaultStrategyPlay(croupier);
    }

    protected abstract Action defaultStrategyPlay(Croupier croupier);
    
    @Override
    public int valeurMain() {
        int total = 0;
        int countAs = 0;
        for (Carte c : main.getListeCartes()) {
            String h = c.getHauteur().toLowerCase();
            int val;
            if ("valet".equals(h) || "dame".equals(h) || "roi".equals(h))
                val = 10;
            else if ("as".equals(h)) {
                val = 11;
                countAs++;
            } else
                val = Integer.parseInt(h);
            total += val;
        }
        while (total > 21 && countAs > 0) {
            total -= 10;
            countAs--;
        }
        return total;
    }

    

    public Strategie getStrategie() {
        return strategie;
    }

    public void setStrategie(Strategie s) {
        this.strategie = s;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setMain(Paquet main) {
        this.main = main;
    }



    public void setScore(int score) {
        this.score = score;
        this.fireChangement();
    }

     /**
     * Permet de savoir si un joueur a fait un blackjack
     */
    public boolean estBlackjack() {
        return this.main.getTaille() == 2 && this.score == 21;
    }

    /**
     * Permet de savoir si un joueur a depassé un total de 21 points
     */
    public boolean estBust() {
        return this.score > 21;
    }

    /**
     * Ajoute une carte à la main de l'acteur et met à jour son score.
     * <p>
     * Le calcul du score gère l'As : il est compté 11 par défaut, sauf si cela
     * ferait dépasser la limite ({@code UnchangeableSettings.NB_SCORE_MAX_PLAYERS}),
     * auquel cas il est compté 1.
     * Notifie les écouteurs du changement.
     *
     * @param c La {@link Carte} reçue.
     */
    public void recevoirCarte(Carte c) {
        main.ajouterCarteAuDessus(c);
        
        // Vérifie si la carte est un As (valeurs 1 et 11)
        if (c.getValeurs().size() > 1) { 
            // C'est un As : tente de compter 11
            if (this.score + 11 > 21 ) {
                this.score++; // Compte 1
            } else {
                this.score += 11; // Compte 11
            }
        } else {
            // Carte normale (2 à 10 ou figure)
            this.score += (int) c.getValeurs().get(0);
        }
        this.fireChangement();
    }

    /**
     * Détermine si la main de l'acteur est "soft" (implique qu'un As compte comme 11
     * sans faire dépasser le score de 21).
     * <p>
     * Cette méthode recalcule le meilleur score possible pour déterminer si
     * un As peut encore être compté comme 11 sans dépasser 21.
     *
     * @return {@code true} si la main est soft, {@code false} sinon.
     */
    public boolean detientSoft() {
        int total = 0;
        int nbAs = 0;

        // 1. Calculer le total en comptant tous les As comme 11
        for (Carte c : this.main.getListeCartes()) {
            int valeur = c.getValeurs().get(0);
            if (c.getValeurs().contains(11)) {
                nbAs++;
                valeur = 11;
            }
            total += valeur;
        }

        // 2. Si le total dépasse 21, on "rabaisse" des As de 11 → 1
        // (Cette boucle permet de trouver le score le plus élevé <= 21)
        while (total > 21 && nbAs > 0) {
            total -= 10; // Convertit un As de 11 à 1 (diminue le total de 10)
            nbAs--;
        }

        // 3. La main est "soft" si, après réduction, il reste au moins un As compté comme 11.
        // Or, dans le calcul ci-dessus, si nbAs est non nul après la boucle, cela signifie
        // que les As restants comptent pour 11 dans le 'total'.
        // Cependant, le code d'origine vérifie simplement si nbAs > 0 après la réduction
        // pour indiquer si *une* configuration soft était possible et utilisée pour atteindre le total.
        
        // Note: La logique simple du code initial est:
        // Si nbAs > 0 à la fin, cela signifie qu'il y avait un As, 
        // et le total final est le score le plus élevé sans bust.
        // Si ce total final est SOFT (i.e., un As compté 11), le nbAs sera > 0.
        return nbAs > 0;
    }



    /**
     * Retourne une représentation textuelle de l'acteur (son nom).
     *
     * @return Le nom de l'acteur.
     */
    @Override
    public String toString() {
        return this.nom;
    }
    

}