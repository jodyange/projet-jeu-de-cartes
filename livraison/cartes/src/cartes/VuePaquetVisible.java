/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes;

import java.awt.*;

/**
 *
 * @author 21911516
 */
public class VuePaquetVisible extends VuePaquet {
    
    protected Paquet paquet;
    private final int largeurCarte = 80;
    private final int hauteurCarte = 100;

    public VuePaquetVisible(Paquet paquet) {
        super(paquet);
        this.paquet = paquet;
        setPreferredSize(new Dimension(700, 120));
    }
    

    @Override
    public void paintComponent(Graphics g){
        Graphics g2D = (Graphics2D) g;
        super.paintComponent(g);
        int x = 10;
        for (int i = 0; i < paquet.getTaille(); i++){
            g2D.drawRect(x, 10, largeurCarte,  hauteurCarte);
            g2D.drawString(paquet.getListeCartes().get(i).toString(), x+5, 60);
            x += largeurCarte +5;
        }
                    
    }

    
    @Override
    public void modeleMisAJour(Object source){
        repaint();
    }
     
}
