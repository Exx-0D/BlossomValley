package src.product;

import src.product.type.PType;

/**
 * Représente un produit avec son prix, sa quantité et son type.
 *
 * @author Iterai
 */
public class Product { // iterai

    // ==================== Attributs ====================

    private int price;
    private int quantity;
    private final PType type;

    // ==================== Constructeur ====================

    /**
     * Initialise les attributs.
     *
     * @author Iterai
     * @param p_price le prix
     * @param p_quantity la quantité
     * @param p_type le type de produit
     */
    public Product(int p_price, int p_quantity, PType p_type) { // iterai
        this.price = p_price;
        this.quantity = p_quantity;
        this.type = p_type;
    }

    // ==================== Getters ====================

    /**
     * Renvoie le prix.
     *
     * @author Iterai
     * @return le prix
     */
    public int getPrice() { // iterai
        return this.price;
    }

    // ------------------------------------------------------------

    /**
     * Renvoie la quantité du produit.
     *
     * @author Iterai
     * @return la quantité
     */
    public int getQuantity() { // iterai
        return this.quantity;
    }

    // ------------------------------------------------------------

    /**
     * Renvoie le type de produit.
     *
     * @author Iterai
     * @return le type de produit
     */
    public PType getType() { // iterai
        return this.type;
    }

    // ==================== Méthodes ====================

    // iterai
    /**
     * Ajoute une quantité déterminée de produit à quantity.
     *
     * @author Iterai
     * @param p_quantity la quantité à ajouter
     */
    public void addQuantity(int p_quantity) { // ajoute une quantité donnée de produit
        this.quantity += p_quantity;
    }

    // ------------------------------------------------------------

    /**
     * Retire une quantité déterminée de produit.
     *
     * @author Iterai
     * @param p_quantity la quantité à retirer
     */
    public void subQuantity(int p_quantity) { // supprime une quantité donnée de produit
        this.quantity -= p_quantity;
    }

}
