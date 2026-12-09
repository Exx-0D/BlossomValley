package src.farm;

import java.util.ArrayList;

import java.util.Scanner;

import src.product.Stock;
import src.space.Structure;
import src.farm.Location;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

public class Farm {
    // fait par Séréna
    private final int size; // taille de la ferme
    private Farmer farmer;
    private Stock stock;
    private ArrayList<Structure> structureList = new ArrayList<>(); // fait par Malak
    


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
    
    public void addSpace (Structure p_space){
        this.spaceList.add(p_space);
    }// fait par Malak pour ajouter une space dans l'arraylist


    public void subSpace (Structure p_space) {
        this.spaceList.remove(p_space);
    }// fait par Malak pour supprimer une space dans l'arraylist



    // Réalisé par Séréna Affiche les informations du fermier (modif : Ambre)
    public void printSummary() {
        System.out.println("Votre nom est " + this.farmer.getName());
        System.out.println("Votre solde est " + this.farmer.getBalance());
        System.out.println("Votre position est " + this.farmer.getPosition());
    }

    public boolean isFree(int x, int y) { // Vérifie si une case est libre - Réalisé par: Théo
        for (Structure space : spaceList) { // Pour chaque espace dans la liste spaceList
            if (space.getPosition().getXPos() == x && space.getPosition().getYPos() == y) { // Vérifie si ses coordonnées correspondent à celles passées en paramètre
                return false; // Si c'est le cas, retourne false (la case n'est pas libre)
            }
        }
        return true; // Sinon, retourne true (la case est libre)
    }
    

    public void mainMenu(){ //menu générale
        // Affichage du menu principal
        System.out.println("Bienvenue dans votre ferme ! Que voulez-vous faire ?");
        System.out.println("1. Afficher le résumé de la ferme"); //stat farm, argent, fermier, ferme
        System.out.println("2. Afficher les produits disponibles dans le stock"); // affiche stock
        for (int i = 0; i < structureList.size(); i++) {
            System.out.println((i + 3) + ". Se rendre à l'emplacement suivant: " + structureList.get(i));
        }
        System.out.println("0. Quitter le jeu");

        System.out.print("Votre choix : "); 

        // Gestion de l'entrée utilisateur
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        
        if (choice == 0) {
            return;
        } else if (choice <= 2) {
            switch (choice) {
                case 1:
                    printSummary();
                    break;
                case 2:
                    stock.visuStock();
                    break;
            }
        } else {
            
        }

        
        
    }

    
}
