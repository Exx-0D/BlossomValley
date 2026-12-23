package src.farm;

import java.util.ArrayList;

import java.util.Scanner;

import src.product.Stock;
import src.space.Structure;
import src.farm.Location;
import java.util.Scanner;
import java.util.HashSet;
import java.util.Set;

/**
 * Représente la ferme, son fermier, son stock et ses structures.
 *
 * @author Séréna
 * @author Malak
 * @author Théo
 * @author Iterai
 * @author Ambre
 */
public class Farm {

    // ==================== Attributs ====================

    // fait par Séréna
    private final int size; // taille de la ferme
    private Farmer farmer;
    private Stock stock;
    private ArrayList<Structure> structureList = new ArrayList<>(); // fait par Malak

    // ==================== Constructeur ====================

    // fait par Séréna
    /**
     * Initialise la ferme.
     *
     * @author Séréna
     * @param p_size la taille
     * @param p_farmer le fermier
     * @param p_stock le stock initial
     */
    public Farm(int p_size, Farmer p_farmer, Stock p_stock) {
        this.size = p_size;
        this.farmer = p_farmer;
        this.stock = p_stock;
    }

    // ==================== Getters / Setters ====================

    // fait par Séréna
    /**
     * Renvoie le fermier de la ferme.
     *
     * @author Séréna
     * @return le fermier associé
     */
    public Farmer getFarmer() {
        return this.farmer;
    }

    // ------------------------------------------------------------

    // fait par Séréna
    /**
     * Renvoie la taille de la ferme.
     *
     * @author Séréna
     * @return la taille
     */
    public int getSize() {
        return this.size;
    }

    // ------------------------------------------------------------

    // fait par Séréna
    /**
     * Renvoie le stock de la ferme.
     *
     * @author Séréna
     * @return le stock actuel
     */
    public Stock getStock() {
        return this.stock;
    }

    // ------------------------------------------------------------

    // fait par Théo
    /**
     * Donne la liste des structures placées dans la ferme (marché et sites de production).
     *
     * @author Théo
     * @return la liste des structures
     */
    public ArrayList<Structure> getStructureList() {
        return this.structureList;
    }

    // ------------------------------------------------------------

    // fait par Séréna
    /**
     * Remplace le stock de la ferme.
     *
     * @author Séréna
     * @param p_stock le nouveau stock
     */
    public void setStock(Stock p_stock) {
        this.stock = p_stock;
    }

    // ==================== Méthodes ====================

    /**
     * Permet d'ajouter une structure, qui occupe une localisation, dans structureList (l'ArrayList) de la ferme.
     *
     * @author Malak
     * @param p_space la structure à ajouter
     */
    public void addSpace(Structure p_space) {
        this.structureList.add(p_space);
    } // fait par Malak pour ajouter une space dans l'arraylist

    // ------------------------------------------------------------

    /**
     * Permet de supprimer une structure, qui occupe une localisation précise dans la ferme, de l'ArrayList structureList.
     *
     * @author Malak
     * @param p_space la structure à supprimer
     */
    public void subSpace(Structure p_space) {
        this.structureList.remove(p_space);
    } // fait par Malak pour supprimer une space dans l'arraylist

    // ------------------------------------------------------------

    // Réalisé par Séréna Affiche les informations du fermier (modif : Ambre) //traduction des prints par Malak
    /**
     * Affiche le nom, le solde et la position du fermier.
     *
     * @author Séréna
     * @author Ambre
     */
    public void printSummary() {
        System.out.println("Your name is => " + this.farmer.getName());
        System.out.println("Your current balance is => " + this.farmer.getBalance());
        System.out.println("Your position is => " + this.farmer.getPosition());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie si une case de la ferme est libre.
     *
     * @author Théo
     * @param x la colonne de la case
     * @param y la ligne de la case
     * @return true si la case est libre, false si elle est occupée
     */
    public boolean isFree(int x, int y) { // Vérifie si une case est libre - Réalisé par: Théo
        for (Structure space : structureList) { // Pour chaque espace dans la liste structureList
            if (space.getPosition().getXPos() == x && space.getPosition().getYPos() == y) { // Vérifie si ses coordonnées correspondent à celles passées en paramètre
                return false; // Si c'est le cas, retourne false (la case n'est pas libre)
            }
        }
        return true; // Sinon, retourne true (la case est libre)
    }

    // ------------------------------------------------------------

    /**
     * Permet d'afficher un visuel de la grille.
     *
     * @author Iterai
     */
    public void printGrid() { //fait par Iterai
        System.out.print("   ");
        for (int colonne = 0; colonne < this.size; colonne++) {
            System.out.print(" " + colonne + "  ");
        }
        System.out.println(); // pour passer a la ligne suivante

        for (int ligne = 0; ligne < this.size; ligne++) { // boucle pour les lignes
            System.out.print(" " + ligne + " ");
            for (int colonne = 0; colonne < this.size; colonne++) { // permet de repérer les colonnes
                String symbol = ". ";
                for (Structure space : structureList) {
                    if (space.getPosition().getXPos() == colonne && space.getPosition().getYPos() == ligne) {
                        if (space.isReady()) {
                            symbol = space.getSymbol() + "*";
                        } else {
                            symbol = space.getSymbol() + " ";
                        }
                    }
                }
                if (this.farmer.getPosition().getXPos() == colonne && this.farmer.getPosition().getYPos() == ligne) {
                    System.out.print("[" + symbol + "]");
                } else {
                    System.out.print(" " + symbol + " ");
                }
            }
            System.out.println(); // pour passer a la ligne suivante
        }
        System.out.println("M = Market, B = Building, A = Cattle, C = Cultivation, * = ready to harvest, [ ] = you");
    }

}
