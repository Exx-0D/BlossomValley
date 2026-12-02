package src.farm;

import java.util.ArrayList;

import src.product.Stock;
import src.space.Space;
import src.farm.Location;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class Farm {
    // fait par Séréna
    private final int size; // taille de la ferme
    private Farmer farmer;
    private Stock stock;
    private Set<Space> spaceSet = new HashSet<>();
    //importer java.util.HashSet;
    //private ArrayList<Space> spaceList = new ArrayList<>();
    // prend un objet space et l’ajoute dans l’arrayliste de space * = Malak
     //ajouter a l’array 


    // fait par Séréna
    public Farm(int p_size, Farmer p_farmer, Stock p_stock) {
        this.size = p_size;
        this.farmer = p_farmer;
        this.stock = p_stock;

    }

    // fait par Séréna
    public Farmer getFarmer() {
        return this.farmer;
    }

    // fait par Séréna
    public int getSize() {
        return this.size;
    }

    // fait par Séréna
    public Stock getStock() {
        return this.stock;
    }

    // fait par Séréna
    public void setStock(Stock p_stock) {
        this.stock = p_stock;
    }
    
    public void addSpace (Space p_space){
        this.spaceList.add(p_space);
    }// fait par Malak pour ajouter une space dans l'arraylist


    public void subSpace (Space p_space) {
        this.spaceList.remove(p_space);
    }// fait par Malak pour supprimer une space dans l'arraylist



    // Réalisé par Séréna Affiche les informations du fermier 
public void printSummary() {
    System.out.println("Your name is " + this.farmer.getName());
    System.out.println("Your balance is " + this.farmer.getBalance());
    System.out.println("Your position is " + this.farmer.getPosition());
}

    public boolean isFree(int x, int y) { // Vérifie si une case est libre - Réalisé par: Théo
        for (Space space : spaceList) { // Pour chaque espace dans la liste spaceList
            if (space.getPosition().getXPos() == x && space.getPosition().getYPos() == y) { // Vérifie si ses coordonnées correspondent à celles passées en paramètre
                return false; // Si c'est le cas, retourne false (la case n'est pas libre)
            }
        }
        return true; // Sinon, retourne true (la case est libre)
    }
    



    
}
