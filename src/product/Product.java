package src.product;

import src.product.type.PType;

public class Product { // iterai

    // ==================== Attributs ====================

    private int price;
    private int quantity;
    private final PType type;

    // ==================== Constructeur ====================

    public Product(int p_price, int p_quantity, PType p_type) { // iterai
        this.price = p_price;
        this.quantity = p_quantity;
        this.type = p_type;
    }

    // ==================== Getters ====================

    public int getPrice() { // iterai
        return this.price;
    }

    // ------------------------------------------------------------

    public int getQuantity() { // iterai
        return this.quantity;
    }

    // ------------------------------------------------------------

    public PType getType() { // iterai
        return this.type;
    }

    // ==================== Méthodes ====================

    // iterai
    public void addQuantity(int p_quantity) { // ajoute une quantité donnée de produit
        this.quantity += p_quantity;
    }

    // ------------------------------------------------------------

    public void subQuantity(int p_quantity) { // supprime une quantité donée de produit
        this.quantity -= p_quantity;
    }

}
