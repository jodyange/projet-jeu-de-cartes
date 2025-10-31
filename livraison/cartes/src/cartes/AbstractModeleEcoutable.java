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
public abstract class AbstractModeleEcoutable {
    
    private List<EcouteurModele> listeEcouteur = new ArrayList<>();
    
    
    public void ajoutEcouteur(EcouteurModele e){
        listeEcouteur.add(e);
    }
    
    public void retraitEcouteur(EcouteurModele e){
        listeEcouteur.remove(e);  
    }
    
    protected void fireChangement(){
        for(EcouteurModele ecouteur : listeEcouteur){
            ecouteur.modeleMisAJour(this);
        }
    }
    
}
