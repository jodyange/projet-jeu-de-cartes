/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes;

/**
 *
 * @author 21911516
 */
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
        return hauteur+"-"+couleur;
    }
    
    
}
