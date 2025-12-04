package controleur;

import modele.*;
import modele.Action;
import vue.*;
import cartes.model.*;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;

/**
 * Contrôleur principal qui fait le lien entre :
 * - le modèle
 * - la vue
 */
public class ControleurBlackjack implements ActionListener {

    private MoteurBlackjack moteur;
    private BlackjackGUI gui;

    // joueur humain courant
    private Joueur joueurHumain;

    public ControleurBlackjack(MoteurBlackjack moteur, BlackjackGUI gui) {
        this.moteur = moteur;
        this.gui = gui;

        // On suppose que le premier joueur de la liste est l'humain
        List<IActeur> acteurs = moteur.getJoueurs();
        if (!acteurs.isEmpty() && acteurs.get(0) instanceof Joueur) {
            this.joueurHumain = (Joueur) acteurs.get(0);
        }

        // On branche le contrôleur sur la VueAction
        gui.getVueAction().addActionListenerToAll(this);

        // // On branche sur les boutons de VueControle
        gui.getVueControle().getMiserBtn().addActionListener(this);
        gui.getVueControle().getDistribuerBtn().addActionListener(this);
        gui.getVueControle().getArreterBtn().addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        try {
            switch (cmd) {
                case "Miser":
                    demanderMise();
                    gui.rafraichirTout();
                    return;

                case "Init":
                    nouvelleDonne();
                    gui.rafraichirTout();
                    return;

                case "Arreter":
                    System.exit(0);
                    return;
                default:
                    break;
            }

            // --- Boutons d'action de jeu (VueAction) ---
            Action action = Action.valueOf(cmd);
            gererActionJoueur(action);

            // Si le joueur a fini son tour
            if (action == Action.NE_RIEN_FAIRE
                    || action == Action.ABANDONNER
                    || action == Action.DOUBLER_SA_MISE
                    || moteur.estBust(joueurHumain)) {

                tourDesIAEtCroupier();
                moteur.calculerResultats();
            }

            gui.rafraichirTout();

        } catch (BJException ex) {
            gui.afficherInfo("Erreur : " + ex.getMessage());
        } catch (IllegalArgumentException ex) {
        }
    }

    /** Demande nom et mise via la VueDemandeMise */
    private void demanderMise() throws BJException {
        VueDemandeMise dialog = gui.getVueDemandeMise();
        dialog.setVisible(true);
        if (!dialog.isValidee()) {
            return;
        }
        String nom = dialog.getNom();
        float mise = dialog.getMise();

        if (joueurHumain == null) {
            throw new BJException("Aucun joueur humain défini.");
        }
        // on met à jour son nom et sa mise
        joueurHumain.setMise(mise);
        joueurHumain.setNom(nom);
    }

    /** Lancer une nouvelle donne : on recrée un paquet et on redistribue */
    private void nouvelleDonne() {

        // Nouveau paquet mélangé
        Paquet nouveauPaquet = cartes.model.FactoryPaquet.createPaquet52Carte();

        // Récupération du croupier actuel
        Croupier croupier = moteur.getCroupier();

        // Récupérer les joueurs
        List<IActeur> acteurs = moteur.getJoueurs();
        ArrayList<Joueur> joueurs = new ArrayList<>();

        for (IActeur acteur : acteurs) {
            if (acteur instanceof Joueur) {
                joueurs.add((Joueur) acteur);
            }
        }

        // Création d'un nouveau moteur
        this.moteur = new MoteurBlackjack(nouveauPaquet, croupier, joueurs);

        // Mise à jour dans la GUI
        gui.setMoteur(moteur);
    }

    /** Gérer un clic d’action pour le joueur humain */
    private void gererActionJoueur(Action action) throws BJException {
        if (joueurHumain == null) {
            throw new BJException("Aucun joueur humain pour jouer.");
        }

        switch (action) {
            case DEMANDER_UNE_CARTE:
                moteur.piocherUneCarte(joueurHumain);
                if (moteur.estBust(joueurHumain)) {
                    gui.afficherInfo("Bust ! Vous avez dépassé 21.");
                }
                break;
            case NE_RIEN_FAIRE:
                // Le joueur termine son tour
                // joueurHumain.setTourTermine(true);
                break;

            case DOUBLER_SA_MISE:
                if (joueurHumain.doubleMise()) {
                    moteur.piocherUneCarte(joueurHumain);
                } else {
                    gui.afficherInfo("Vous n'avez pas assez d'argent pour doubler.");
                }
                break;

            case ABANDONNER:
                joueurHumain.perdreMise();
                gui.afficherInfo("Vous abandonnez ce tour.");
                break;
        }
    }

    /** Laisser les IA et le croupier jouer leur tour automatiquement */
    private void tourDesIAEtCroupier() {
        for (IActeur a : moteur.getJoueurs()) {
            if (a == joueurHumain)
                continue;

            boolean continuer = true;
            while (continuer) {
                Action act = a.play(moteur);
                switch (act) {
                    case DEMANDER_UNE_CARTE:
                        moteur.piocherUneCarte(a);
                        if (moteur.estBust(a)) {
                            continuer = false;
                        }
                        break;
                    case DOUBLER_SA_MISE:
                        if (a.doubleMise()) {
                            moteur.piocherUneCarte(a);
                        }
                        continuer = false;
                        break;
                    case ABANDONNER:
                    case NE_RIEN_FAIRE:
                    default:
                        continuer = false;
                        break;
                }
            }
        }
    }
}
