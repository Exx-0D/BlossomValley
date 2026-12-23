package src.space.prodsite;

import src.space.Structure;
import src.farm.Location;
import src.product.type.PType;
import src.product.Stock;
import src.farm.Farm;
import java.util.Scanner;

public abstract class ProdSite extends Structure {

    // ==================== Attributs ====================

    private final int tproduction;
    private final int qproduction;
    private static int price = 100; // Partager entre toutes les instances de ProdSite
    protected boolean collectStatus = false;

    // ==================== Constructeur ====================

    public ProdSite(Location p_position, int p_tproduction, int p_qproduction) { // Constructeur de la classe ProdSite - Réalisé par: Théo
        super(p_position); // Appelle le constructeur de la classe mère Structure
        this.tproduction = p_tproduction;
        this.qproduction = p_qproduction;
    }

    // ==================== Getters ====================

    public static int getPrice() { // Récupère le prix d'achat du bâtiment de production - Réalisé par: Théo
        return price;
    }

    // ------------------------------------------------------------

    public int getTproduction() { // Récupère le temps de production du bâtiment de production - Réalisé par: Théo
        return this.tproduction;
    }

    // ------------------------------------------------------------

    public int getQproduction() { // Récupère la quantité de production du bâtiment de production - Réalisé par: Théo
        return this.qproduction;
    }

    // ==================== Méthodes ====================

    public abstract void resetStatus(); //Iterai

    // ------------------------------------------------------------

    public abstract void startProduction(PType type); // Iterai

    // ------------------------------------------------------------

    public abstract PType getType(); // Théo

    // ------------------------------------------------------------

    public void collect(Stock dico) { // Théo
        if (this.collectStatus) {
            this.collectStatus = false;
            dico.addStock(this.getType(), this.getQproduction());
            this.resetStatus();
        }
    }

    // ------------------------------------------------------------

    @Override
    public boolean isReady() { // Théo
        return this.collectStatus;
    }

    // ------------------------------------------------------------

    @Override
    public String toString() { // Théo
        return this.getClass().getSimpleName() + " : " + this.getType() + " " + this.getPosition();
    }

    // ------------------------------------------------------------

    public abstract void printMenu(); // Théo

    // ------------------------------------------------------------

    /**
     * Définit le menu des sites de production.
     *
     * @author Séréna
     * @author Emilie
     * @param farm la ferme du joueur
     * @param scanner la saisie
     */
    public abstract void menuProdsite(Farm farm, Scanner scanner); //Serena et emilie

}
