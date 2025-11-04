/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package modele;

import cartes.*;
import cartes.model.*;

/**
 *
 * @author 21911516
 */
public interface IJoueur {
    
    public String getNom();
    public Paquet getMain();
    public double getMise();
    public double getGain();
    public void jouer(RegleBlackjack modeDeJeu);
    
}
