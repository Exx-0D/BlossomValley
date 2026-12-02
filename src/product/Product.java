package src.product;

import src.product.type.PType;

public class Product {

    private int price;
    private int quantity;
    private PType type;
    
    public Product (int p_price, int p_quantity, PType p_type ){
        this.price = p_price ;
        this.quantity = p_quantity ;
        this.type = p_type ;
    }

    public int getPrice(){
        return price ;
    }

    public int getQuantity(){
        return quantity ;
    }

    public Ptype getType(){
        return type ;
    }

    public void addQuantity(int quantity) {
        
    }

    public void subQuantity(int quantity) {
        
    }



}