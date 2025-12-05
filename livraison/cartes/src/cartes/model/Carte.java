
package cartes.model;

import java.util.ArrayList;

public class Carte {

    /**
     * La hauteur ou le rang de la carte (ex: "As", "Roi", "2", etc.).
     */
    private String hauteur;
    private String couleur;

    /**
     * Une liste des valeurs numériques possibles de la carte. Pour la plupart des cartes,
     * cette liste ne contient qu'un seul élément. Pour l'As, elle contient [1, 11].
     */
    private ArrayList<Integer> valeurs;

    public Carte(String hauteur, String couleur) {
        this.hauteur = hauteur;
        this.couleur = couleur;
        this.valeurs = new ArrayList<>();
        this.definirValeurs();

    }

    //Retourne la valeur d'une carte 
    private void definirValeurs(){

        switch (this.getHauteur()) {
            case "As":
                this.valeurs.add(1);
                this.valeurs.add(11);
                break;
            case "Roi":
                this.valeurs.add(10);
                break;
            case "Dame":
                this.valeurs.add(10);
                break;
            case "Valet":
                this.valeurs.add(10);
                break;
            default:
                try {
                    this.valeurs.add(Integer.parseInt(this.getHauteur()));
                } catch (NumberFormatException e) {
                    System.err.println(e.getMessage());
                    return;
                }
        }
    }

    public String getHauteur() {
        return hauteur;
    }

    public String getCouleur() {
        return couleur;
    }

    /**
     * Retourne la liste des valeurs numériques possibles de la carte.
     *
     * @return Une {@code ArrayList<Integer>} contenant les valeurs possibles de la carte.
     */
    public ArrayList<Integer> getValeurs(){
        return this.valeurs;
    }

    @Override
    public String toString() {
        return hauteur + " \n " + couleur;
    }

}
