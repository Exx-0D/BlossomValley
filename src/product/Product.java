package src.product;

import src.product.type.PType;

public class Product { // iterai

    private int price;
    private int quantity;
    private final PType type;

    public Product(int p_price, int p_quantity, PType p_type) {// iterai
        this.price = p_price;
        this.quantity = p_quantity;
        this.type = p_type;
    }

    public int getPrice() {// iterai
        return this.price;
    }

    public int getQuantity() { // iterai
        return this.quantity;
    }

    public PType getType() { // iterai
        return this.type;
    }

    // iterai
    public void addQuantity(int p_quantity) { // ajoute une quantité donnée de produit
        this.quantity += p_quantity;
    }

    public void subQuantity(int p_quantity) { // supprime une quantité donée de produit
        this.quantity -= p_quantity;
    }

}