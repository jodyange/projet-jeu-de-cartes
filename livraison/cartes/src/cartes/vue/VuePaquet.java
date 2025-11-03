/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes.vue;

import javax.swing.*;
import cartes.model.*;
import cartes.utils.*;


public abstract class VuePaquet extends JPanel implements EcouteurModele{
    
    protected Paquet paquet;

    public VuePaquet(Paquet paquet) {
        this.paquet = paquet;
        paquet.ajoutEcouteur(this);
    }

    @Override
    public void modeleMisAJour(Object source){
        repaint();
    }

    public Paquet getPaquet() {
        return paquet;
    }
    
    
    
    
    
}
