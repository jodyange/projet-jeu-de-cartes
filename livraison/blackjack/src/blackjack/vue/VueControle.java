package vue;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionListener;

import javax.swing.JPanel;


public class VueControle extends JPanel {
    private final int centerX = 250;
    private final int centerY = 250;
    private final int radius = 100;

    private VueBouton miserBtn;
    private VueBouton arreterBtn;
    private VueBouton distribuerBtn;
    private VueBouton autreBtn;

    public VueControle(ActionListener listerner) {

        setLayout(null);
        setPreferredSize(new Dimension(500, 500));
        setOpaque(false);
        miserBtn = makeBtn("Miser", 0, 4, listerner);
        arreterBtn = makeBtn("Arreter", 1, 4, listerner);
        distribuerBtn = makeBtn("Init", 2, 4, listerner);
        autreBtn = makeBtn("Rejouer", 3, 4, listerner);

        add(miserBtn);
        add(arreterBtn);
        add(distribuerBtn);
        add(autreBtn);
    }

    private VueBouton makeBtn(String name, int i, int n, ActionListener listerner) {
        double angle = 2 * Math.PI * i / n - Math.PI / 2;
        int x = (int) (centerX + radius * Math.cos(angle));
        int y = (int) (centerY + radius * Math.sin(angle));

        VueBouton bouton = new VueBouton(name);
        bouton.setBounds(x - 50, y - 50, 100, 100);
        bouton.addActionListener(listerner);
        return bouton;
    }

    public VueBouton getMiserBtn() {
        return this.miserBtn;
    }

    public VueBouton getArreterBtn() {
        return this.arreterBtn;
    }

    public VueBouton getDistribuerBtn() {
        return this.distribuerBtn;
    }

    public VueBouton getRejouerBtn() {
        return autreBtn;
    }

  

    @Override
    protected void paintComponent(Graphics g) {
        // on ne peint pas de fond ici, donc transparence réelle
        Graphics2D g2 = (Graphics2D) g.create();
        g2.dispose();
    }
}
