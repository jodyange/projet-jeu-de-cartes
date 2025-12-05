package vue;
import cartes.utils.*;

import javax.swing.*;
import java.awt.*;
import cartes.utils.EcouteurModele;
import modele.Argent;
import modele.Joueur;

/**
 * VueArgent — représente graphiquement une somme d'argent.
 * Affiche le montant dans un rectangle stylisé avec une couleur et un texte formaté.
 */
public class VueArgent extends JPanel implements EcouteurModele { 

    private Argent argent;
    private JLabel labelValeur;

    public VueArgent(String titre, Argent argent) {
        this.argent = argent;
        this.argent.ajoutEcouteur(this);

        setPreferredSize(new Dimension(150, 60));
        setBackground(new Color(25, 25, 25)); // fond sombre élégant
        setBorder(BorderFactory.createLineBorder(new Color(218, 165, 32), 3, true)); // doré
        setLayout(new BorderLayout());

        // --- Titre en haut ---
        JLabel labelTitre = new JLabel(titre, SwingConstants.CENTER);
        labelTitre.setFont(new Font("Arial", Font.BOLD, 14));
        labelTitre.setForeground(new Color(218, 165, 32)); // doré
        add(labelTitre, BorderLayout.NORTH);

        // --- Valeur en grand ---
        labelValeur = new JLabel(formatValeur(argent.getMontant()), SwingConstants.CENTER);
        labelValeur.setFont(new Font("Arial", Font.BOLD, 18));
        labelValeur.setForeground(Color.WHITE);
        add(labelValeur, BorderLayout.CENTER);

        // On s’abonne au modèle
        argent.ajoutEcouteur(this);

    }

    /** Met à jour la valeur affichée lorsque le modèle change */
    @Override
    public void modeleMisAJour(Object source) {
        if (source == this.argent) {
            labelValeur.setText(formatValeur(argent.getMontant()));
        }
    }

    /** Formate la valeur (ex: 150.00 €) */
    private String formatValeur(float montant) {
        return String.format("%.2f €", montant);
    }

    /** Permet de changer le montant manuellement (utile pour les tests) */
    public void setValeur(float nouvelleValeur) {
        labelValeur.setText(formatValeur(nouvelleValeur));
    }

    
}
