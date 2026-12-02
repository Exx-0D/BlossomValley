package src.farm;

import java.util.ArrayList;

import src.product.Stock;
import src.space.Space;

public class Farm {
    // fait par Séréna
    private final int size; // taille de la ferme
    private Farmer farmer;
    private Stock stock;
    private ArrayList<Space> spaceList = new ArrayList<>();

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

}