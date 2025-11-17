
package cartes.model;

public class Carte {

    private String hauteur;
    private String couleur;

    public Carte(String hauteur, String couleur) {
        this.hauteur = hauteur;
        this.couleur = couleur;

    }

    public String getHauteur() {
        return hauteur;
    }

    public String getCouleur() {
        return couleur;
    }

    @Override
    public String toString() {
        return hauteur + " \n " + couleur;
    }

}
