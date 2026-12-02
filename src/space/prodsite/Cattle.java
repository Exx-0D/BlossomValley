package src.space.prodsite;

import src.product.type.CaType;
import src.space.prodsite.ProdSite;
import src.farm.Location;

public class Cattle extends ProdSite {
    private final CaType animal;
    private boolean feedStatus = false;

    public Cattle(Location p_position, int p_tproduction, int p_qproduction, boolean p_collectStatus, CaType p_animal) { //constructeur (Ambre) 
        super(p_position, p_tproduction, p_qproduction, p_collectStatus); //appel position de location, appel tprod, qprod et collectstatus de prodsite (Ambre)
        this.animal = p_animal;
    }

    public CaType getAnimal() { //get type animal (Ambre)
        return this.animal;
    }


}