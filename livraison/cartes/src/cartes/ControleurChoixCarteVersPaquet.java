/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes;

import java.awt.event.*;

/**
 *
 * @author 21911516
 */
public class ControleurChoixCarteVersPaquet implements MouseListener {
    private VuePaquetVisible vueSource;
    private Paquet destination;

    public ControleurChoixCarteVersPaquet(VuePaquetVisible vueSource, Paquet destination) {
        this.vueSource = vueSource;
        this.destination = destination;
        vueSource.addMouseListener(this);
    }
    
    

    @Override
    public void mouseClicked(MouseEvent e) {
         Carte carte = vueSource.paquet.retirerPremiereCarte();
         if(carte!=null){
             destination.ajouterCarteEnDessous(carte);
         }
    }



    public void mousePressed(MouseEvent me) {
    }

    public void mouseReleased(MouseEvent me) {
    }

    public void mouseEntered(MouseEvent me) {
        
    }

    public void mouseExited(MouseEvent me) {
   }
    
 
    
}
