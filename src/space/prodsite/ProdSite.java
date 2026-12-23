package src.space.prodsite;

import src.space.Structure;
import src.farm.Location;
import src.product.type.PType;
import src.product.Stock;
import src.farm.Farm;
import java.util.Scanner;

/**
 * Représente un site de production. Classe mère de Building, Cattle et Cultivation.
 *
 * @author Théo
 * @author Iterai
 * @author Séréna
 * @author Emilie
 */
public abstract class ProdSite extends Structure {

    // ==================== Attributs ====================

    private final int tproduction;
    private final int qproduction;
    protected int price = 100;
    protected boolean collectStatus = false;

    // ==================== Constructeur ====================

    /**
     * Crée un site de production.
     *
     * @author Théo
     * @param p_position la position du site dans la ferme
     * @param p_tproduction le temps de production en secondes
     * @param p_qproduction la quantité produite à chaque récolte
     */
    public ProdSite(Location p_position, int p_tproduction, int p_qproduction) { // Constructeur de la classe ProdSite - Réalisé par: Théo
        super(p_position); // Appelle le constructeur de la classe mère Structure
        this.tproduction = p_tproduction;
        this.qproduction = p_qproduction;
    }

    // ==================== Getters ====================

    /**
     * Donne le prix d'achat d'un site de production : 100 par défaut, 300 pour un élevage et 600 pour un bâtiment.
     *
     * @author Théo
     * @return le prix en pièces
     */
    public int getPrice() { // Récupère le prix d'achat du bâtiment de production - Réalisé par: Théo
        return this.price;
    }

    // ------------------------------------------------------------

    /**
     * Donne le temps de production du site.
     *
     * @author Théo
     * @return le temps en secondes
     */
    public int getTproduction() { // Récupère le temps de production du bâtiment de production - Réalisé par: Théo
        return this.tproduction;
    }

    // ------------------------------------------------------------

    /**
     * Donne la quantité produite à chaque récolte.
     *
     * @author Théo
     * @return la quantité produite
     */
    public int getQproduction() { // Récupère la quantité de production du bâtiment de production - Réalisé par: Théo
        return this.qproduction;
    }

    // ==================== Méthodes ====================

    /**
     * Remet le site à son état de départ. Méthode abstraite, réécrite dans les classes filles.
     *
     * @author Iterai
     */
    public abstract void resetStatus(); //Iterai

    // ------------------------------------------------------------

    /**
     * Lance la production du type demandé. Méthode abstraite, réécrite dans les classes filles.
     *
     * @author Iterai
     * @param type le type de produit
     */
    public abstract void startProduction(PType type); // Iterai

    // ------------------------------------------------------------

    /**
     * Donne le type de produit fabriqué par le site.
     *
     * @author Théo
     * @return le type de produit
     */
    public abstract PType getType(); // Théo

    // ------------------------------------------------------------

    /**
     * Récolte la production si elle est prête : l'ajoute au stock et réinitialise le site.
     *
     * @author Théo
     * @param dico le stock qui reçoit la production
     */
    public void collect(Stock dico) { // Théo
        if (this.collectStatus) {
            this.collectStatus = false;
            dico.addStock(this.getType(), this.getQproduction());
            this.resetStatus();
        }
    }

    // ------------------------------------------------------------

    /**
     * Indique si la production est prête à être récoltée.
     *
     * @author Théo
     * @return true si la production est prête, false sinon
     */
    @Override
    public boolean isReady() { // Théo
        return this.collectStatus;
    }

    // ------------------------------------------------------------

    /**
     * Donne le nom du site, son type de produit et sa position.
     *
     * @author Théo
     * @return le texte affiché dans le menu
     */
    @Override
    public String toString() { // Théo
        return this.getClass().getSimpleName() + " : " + this.getType() + " " + this.getPosition();
    }

    // ------------------------------------------------------------

    /**
     * Affiche le menu du site de production.
     *
     * @author Théo
     */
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
    public abstract void menuProdsite(Farm farm, Scanner scanner); //Séréna et Emilie

}
