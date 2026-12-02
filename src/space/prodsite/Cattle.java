package src.space.prodsite;

import src.product.type.CaType;
import src.farm.Location;

public class Cattle extends ProdSite {

    private CaType animal;
    private boolean feedStatus;

    public Cattle(Location position, int tproduction, int qproduction, boolean collectStatus) {
        super(position, tproduction, qproduction, collectStatus); 
        this.feedStatus = false;
    }

    public CaType getAnimal() { 
        return animal;
    }


}