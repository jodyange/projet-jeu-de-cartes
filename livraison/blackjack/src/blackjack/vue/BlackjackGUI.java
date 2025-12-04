package vue;

import javax.swing.*;

import controleur.ControleurBlackjack;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import modele.*;
import modele.Action;

/**
 * Fenêtre principale représentant le plateau complet du Blackjack.
 * Contient le croupier, les joueurs et les actions possibles.
 */
public class BlackjackGUI extends JFrame implements ActionListener {

    private MoteurBlackjack blackjack;
    private VueCroupier vueCroupier;
    private ArrayList<VueJoueur> vuesJoueurs;
    private VueAction vueAction;
    private JPanel plateauPanel;
    private VueControle vueControle;
    private boolean miser = false;
    private VueDemandeMise vueDemandeMise;

    public BlackjackGUI(MoteurBlackjack blackjack) {
        super("🎰 Blackjack - Table de jeu");
        this.blackjack = blackjack;
        this.vueDemandeMise = new VueDemandeMise(this);
        this.vuesJoueurs = new ArrayList<>();
  

        // ---- Paramètres de la fenêtre ----
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(InterfaceSetting.WIDTH - 50, InterfaceSetting.HEIGHT - 20);
        setLocationRelativeTo(null);
        setResizable(false);

        // ---- Conteneur principal (plateau) ----
        plateauPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                // Dégradé de fond (vert foncé → noir)
                Graphics2D g2 = (Graphics2D) g;
                GradientPaint gp = new GradientPaint(
                        0, 0, new Color(0, 90, 0),
                        0, getHeight(), Color.BLACK);
                g2.setPaint(gp);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Halo central (effet table de jeu)
                RadialGradientPaint rgp = new RadialGradientPaint(
                        new Point(getWidth() / 2, getHeight() / 2),
                        300,
                        new float[] { 0f, 1f },
                        new Color[] { new Color(0, 150, 0, 180), new Color(0, 0, 0, 0) });
                g2.setPaint(rgp);
                g2.fillOval(getWidth() / 2 - 300, getHeight() / 2 - 150, 600, 300);
            }
        };
        plateauPanel.setLayout(new BorderLayout());
        plateauPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // ---- Vue du croupier ----
        vueCroupier = new VueCroupier(blackjack.getCroupier());
        vueCroupier.setPreferredSize(InterfaceSetting.DIMENSION_CROUPIER);
        plateauPanel.add(vueCroupier, BorderLayout.NORTH);

        // ---- Vue des joueurs ----
        JPanel panelJoueurs = new JPanel(new FlowLayout(FlowLayout.CENTER, 50, 10));
        panelJoueurs.setOpaque(false);

        vueControle = new VueControle(this);
        panelJoueurs.add(vueControle);

        for (IActeur joueur : blackjack.getJoueurs()) {
            VueJoueur vueJoueur = new VueJoueur(joueur, false);
            vuesJoueurs.add(vueJoueur);
            panelJoueurs.add(vueJoueur);
        }

        // ---- Vue des actions ----
        vueAction = new VueAction(this);
        panelJoueurs.add(vueAction);

        plateauPanel.add(panelJoueurs, BorderLayout.SOUTH);

        setContentPane(plateauPanel);
    }

    public VueCroupier getVueCroupier() {
        return vueCroupier;
    }

    public VueAction getVueAction() {
        return vueAction;
    }

    public VueControle getVueControle() {
        return vueControle;
    }

    public VueDemandeMise getVueDemandeMise() {
        return vueDemandeMise;
    }

    public void setMoteur(MoteurBlackjack moteur) {
        this.blackjack = moteur;
        rafraichirTout();
    }

    /** Rafraîchir toutes les vues (croupier + joueurs) */
    public void rafraichirTout() {
        vueCroupier.rafraichir();
        for (VueJoueur vj : vuesJoueurs) {
            vj.modeleMisAJour(vj);
        }
        plateauPanel.revalidate();
        plateauPanel.repaint();
    }

    /** Boîte d’info "casino" */
    public void afficherInfo(String message) {
        new InfoVue(this, message).setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        //tout est géré par ControleurBlackjack
    }
}
