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
public class VuePaquetCache extends VuePaquet {
    
    private Paquet paquet;

    public VuePaquetCache(Paquet paquet) {
        super(paquet);
        this.paquet = paquet;
        setPreferredSize(new Dimension(80, 120));
    }
    
    @Override
    public void paintComponent(Graphics g){
        Graphics g2D = (Graphics2D) g;
        
        super.paintComponent(g);
        if(paquet.getTaille()>0){
            g2D.setColor(Color.BLACK);
            g2D.fillRect(10, 10, 60, 90);
            g2D.setColor(Color.WHITE);
            g2D.drawString(""+paquet.getTaille(), 35, 60);
        }
        
           
        
    }    
    
    
    @Override
    public void modeleMisAJour(Object source){
        repaint();
    }
      
    
}
