package src.space.prodsite;

import src.product.type.BuType;
import src.space.prodsite.ProdSite;
import src.farm.Location;

public class Building extends ProdSite { // Emilie
    private final BuType type; 
    private boolean startStatus = false; //false = pas de prod
    
    public Building(Location p_position, int p_tproduction, int p_qproduction, BuType p_function) { // Constructeur de la classe Building - Emilie
        super(p_position, p_tproduction, p_qproduction); // Appelle le constructeur de la classe mère ProdSite
        this.type = p_function;
    }

    @Override 
    public BuType getType(){ // retourne la fonction du bâtiment - Emilie
        return this.type;
    }

    @Override
    public void resetStatus(){ //reset du status (Ambre)
        this.startStatus=false;
    }
}