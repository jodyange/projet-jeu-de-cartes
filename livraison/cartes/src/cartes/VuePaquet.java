/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes;

import javax.swing.*;

/**
 *
 * @author 21911516
 */
public abstract class VuePaquet extends JPanel implements EcouteurModele{
    
    protected Paquet paquet;

    public VuePaquet(Paquet paquet) {
        this.paquet = paquet;
        paquet.ajoutEcouteur(this);
    }
    
    
    
    
    
}
