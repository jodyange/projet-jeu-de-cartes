
package cartes.vue;

import java.awt.*;

import cartes.model.*;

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
        setPreferredSize(new Dimension(650, 120));
    }
    

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        Graphics2D g2D = (Graphics2D) g;
        g2D.setFont(new Font("SansSerif", Font.PLAIN, 12));
        
        int x = 10;
        for (int i = 0; i < paquet.getTaille(); i++){
            Carte carte = paquet.getListeCartes().get(i);
            g2D.setColor(Color.WHITE);
            g2D.fillRoundRect(x, 10, largeurCarte,  hauteurCarte,10, 10);
            g2D.setColor(Color.BLACK);
            g2D.drawRoundRect(x, 10, largeurCarte, hauteurCarte, 10, 10);

            //g2D.setColor(Color.BLACK);
            g2D.drawString(carte.getHauteur().toString(), x + 5, 25);
            g2D.drawString(carte.getCouleur().toString(), x + 5, 45);
            //g2D.drawString(carte.toString(), x + 5, 60);
            x += largeurCarte +5;
        }

        int largeurTotale = paquet.getTaille() * (largeurCarte + 5) + 10;
        int hauteurTotale = hauteurCarte + 20;
        setPreferredSize(new Dimension(largeurTotale, hauteurTotale));
        revalidate();
                    
    }

    
    @Override
    public void modeleMisAJour(Object source){
        repaint();
    }
     
}
