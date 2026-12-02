package src.space.prodsite;

import src.space.Space;
import src.farm.Location;

public class ProdSite extends Space {

    private final int tproduction;
    private final int qproduction;
    private static int price = 100;
    private boolean collectStatus;

    public ProdSite(Location position, int tproduction, int qproduction, boolean collectStatus) {
        super(position);
        this.tproduction = tproduction;
        this.qproduction = qproduction;
        this.collectStatus = collectStatus;
    }

    public int getPrice() {
        return price;
    }

    public int getTproduction() {
        return this.tproduction;
    }

    public int getQproduction() {
        return this.qproduction;
    }
    
}
