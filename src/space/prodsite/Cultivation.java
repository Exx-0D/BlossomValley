package src.space.prodsite;

import src.product.type.CrType;

public class Cultivation {
    
    private CrType crops;
    private boolean plantStatus;
    private boolean waterStatus;
    
    public Cultivation(CrType crops, boolean plantStatus, boolean waterStatus) {
        this.crops = crops;
        this.plantStatus = plantStatus;
        this.waterStatus = waterStatus;
    }

    public CrType getCrops() {
        return crops;
    }
}