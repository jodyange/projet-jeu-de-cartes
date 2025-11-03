
package cartes.vue;

import java.awt.*;
import javax.swing.*;
import cartes.model.*;
//import cartes.vue.*;
import cartes.controleur.*;

/**
 *
 * @author 21911516
 */
public class GuiPaquet extends JFrame {
    
    private Paquet pioche;
    private Paquet main;
    private Paquet defausse;

    private VuePaquetCache vuePiocheCache;
    private VuePaquetVisible vueMain;
    private VuePaquetVisible vueDefausse;

    public GuiPaquet() {
 
        super("Jeu de 52 cartes");
        Container cp = this.getContentPane();
        cp.setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));
        
        JLabel labelPioche = new JLabel("Pioche cachée");
        JLabel labelMain = new JLabel("Main");
        JLabel labelDefausse = new JLabel("Defausse");
        
        
        // Modèles
        pioche = FactoryPaquet.createPaquet52Carte();
        main = new Paquet();
        defausse = new Paquet();

        // Vues
        vuePiocheCache = new VuePaquetCache(pioche);
        vueMain = new VuePaquetVisible(main);
        vueDefausse = new VuePaquetVisible(defausse);

        // Contrôleurs
        ControleurPiocheVersPaquet controleurPiocheVersPaquet = new ControleurPiocheVersPaquet(vuePiocheCache, main);
        ControleurChoixCarteVersPaquet controleurChoixCarteVersPaquet = new ControleurChoixCarteVersPaquet(vueMain, defausse);
        ControleurPiocheVersPaquet controleurPiocheVersPaquet1 = new ControleurPiocheVersPaquet(vueDefausse, pioche);
        
        JPanel panelPioche = new JPanel(new BorderLayout());
        JScrollPane scrollPioche = new JScrollPane(vuePiocheCache, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPioche.getHorizontalScrollBar().setUnitIncrement(16);
        panelPioche.add(vuePiocheCache);
        
        
        JPanel panelMain = new JPanel(new BorderLayout());
        JScrollPane scrollMain = new JScrollPane(vueMain, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollMain.getHorizontalScrollBar().setUnitIncrement(16); // Vitesse de défilement
        panelMain.add(scrollMain);
        
        
        JPanel panelDefausse = new JPanel(new BorderLayout());
        JScrollPane scrollDefausse = new JScrollPane(vueDefausse, JScrollPane.VERTICAL_SCROLLBAR_NEVER, JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollDefausse.getHorizontalScrollBar().setUnitIncrement(16);
        panelDefausse.add(scrollDefausse);
        
        
        cp.add(labelPioche);
        cp.add(panelPioche);
        
        cp.add(labelMain);
        cp.add(panelMain);
        
        cp.add(labelDefausse);
        cp.add(panelDefausse);
        this.pack();
        this.setVisible(true);
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);        

        
        
        JFrame fenetre2 = new JFrame("Pioche visible");
        VuePaquetVisible vuePiocheVisible = new VuePaquetVisible(pioche);
        fenetre2.add(vuePiocheVisible);
        fenetre2.pack();
        fenetre2.setVisible(true);     

        
        
    }
    

    
}
