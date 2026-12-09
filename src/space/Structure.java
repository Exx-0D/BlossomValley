package src.space;

import src.farm.Location;

//Fait par Séréna
public abstract class Structure {
    private Location position;

    // Fait par Séréna
    public Structure(Location p_position) {
        this.position = p_position;
    }

    // Fait par Séréna
    public Location getPosition() {
        return this.position;
    }

    public abstract void menuProdsite(); //Serena et emilie 

}