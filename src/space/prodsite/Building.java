package src.space.prodsite;

import src.product.type.BuType;
import src.space.prodsite.ProdSite;
import src.farm.Location;

public class Building extends ProdSite { // Emilie
    private final BuType function; 
    private boolean startStatus = false;
    
    public Building(Location p_position, int p_tproduction, int p_qproduction, boolean p_collectStatus, BuType p_function) { // Constructeur de la classe Building - Emilie
        super(p_position, p_tproduction, p_qproduction, p_collectStatus); // Appelle le constructeur de la classe mère ProdSite
        this.function = p_function;
    }

    public BuType getFunction(){ // retourne la fonction du bâtiment - Emilie
        return this.function;
    }

}