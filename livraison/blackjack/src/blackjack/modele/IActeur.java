package modele;

import cartes.model.Paquet;

public interface IActeur {
    String getNom();

    Paquet getMain();

    Argent getArgent();

    int valeurMain(); // calcule la valeur de la main d'un acteur

    Action play(Croupier croupier); // joue selon sa strategie

    boolean estBlackjack();

    boolean estBust();

    boolean detientSoft();


    int getScore();



}
