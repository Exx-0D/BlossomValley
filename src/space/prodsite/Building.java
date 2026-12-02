package src.space.prodsite;

import src.product.type.BuType;

public class Building {
    
    private BuType function; //fonction du building 
    private boolean startStatus;
    
    public Building(BuType function, boolean startStatus) {
        this.function = function;
        this.startStatus = startStatus;
    }

    public BuType getFunction(){
        return function;
    }

}