package src.farm;

import java.util.ArrayList;
import java.util.List;

import src.product.Stock;
import src.space.Space;

public class Farm {  

    private final int size; //taille de a ferme
    private Farmer farmer; 
    private Stock stock; 
    ArrayList<Space> Spacelist = new ArrayList<>();


public Farm(int si, Farmer f, Stock st){
this.size = si; 
this.farmer = f; 
this.stock = st; 

}

public Farmer getFarmer(){
    return this.farmer;
}

public int getSize(){
    return this.size;
}

public Stock getStock(){
    return this.stock;
}

public void setStock (Stock stock){
    this.stock = stock;
}

}

