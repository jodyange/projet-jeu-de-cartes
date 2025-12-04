package modele;

import cartes.model.Paquet;

public interface IActeur {
    String getNom();

    Paquet getMain();

    double getMise();

    double getGain();

    double getArgent();

    int valeurMain(); // calcule la valeur de la main d'un acteur

    Action play(MoteurBlackjack moteur); // joue selon sa strategie

    void gagner(double somme);

    void perdreMise();

    boolean doubleMise();


    int getScore();



}
