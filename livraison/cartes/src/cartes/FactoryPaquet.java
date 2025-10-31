/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cartes;

import java.util.*;

/**
 *
 * @author 21911516
 */
public class FactoryPaquet {
    private static String[] couleur = {"piques","coeurs","carreaux","trefles"};
    private static String[] hauteur = {"2","3","4","5","6","7","8","9","10","Valet","Dame","Roi","As"};
    
    
    public static Paquet createPaquet52Carte(){
        Paquet p = new Paquet();
        for(String color : couleur){
            for(String h : hauteur){
                Carte c = new Carte(h,color);
                p.ajouterCarteEnDessous(c);
            }
            
        }
        p.melangerCarte();
        return p;
    }
        
}
    
