package modele;

import cartes.model.Carte;
import cartes.model.Paquet;
import strategie.Strategie;

/**
* Classe abstraite représentant un acteur du jeu (Joueur, Croupier).
* Chaque acteur a une main, un score, de l'argent, et une stratégie de jeu.
* Cette classe fournit des méthodes pour gérer les cartes, calculer le score,
    et interagir avec la stratégie du joueur.
*
* @author ADEKOYA
*/

public abstract class AbstractActeur implements IActeur {

    protected String nom;
    protected Paquet main;
    protected double mise;
    protected double gain;
    protected double argent;
    protected Strategie strategie;
    protected int score;


    public AbstractActeur(String nom, Paquet main, double mise, double argent, Strategie strategie) {

        this.nom = nom;
        this.main = main;
        this.mise = mise;
        this.argent = argent;
        this.strategie = strategie;
        this.gain = 0;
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
    public double getMise() {
        return mise;
    }

    @Override
    public double getGain() {
        return gain;
    }

    @Override
    public double getArgent() {
        return argent;
    }

    public int getScore() {
        return this.score;
    }

    @Override
    public void gagner(double somme) {
        if (somme <= 0) {
            return;
        }
        this.gain += somme;
        this.argent += somme;
        this.mise = 0;
    }

    @Override
    public void perdreMise() {
        this.mise = 0;
    }

    @Override
    public boolean doubleMise() {
        if (argent >= mise) {
            argent -= mise;
            mise = mise * 2;
            return true;
        }
        return false;
    }

    @Override
    public Action play(MoteurBlackjack moteur) {
        if (strategie != null) {
            return strategie.jouer(this, moteur);
        }
        // croupier ou humain
        return defaultStrategyPlay(moteur);
    }

    protected abstract Action defaultStrategyPlay(MoteurBlackjack moteur);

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

    public void setMise(double mise) {
        this.mise = mise;
    }

    public void setGain(double gain) {
        this.gain = gain;
    }

    public void setArgent(double argent) {
        this.argent = argent;
    }

    public void setScore(int score) {
        this.score = score;
    }
    

}