package src.space;

import src.farm.Location;
import src.farm.Farm;
import java.util.Scanner;

//Fait par Séréna
public abstract class Structure {

    // ==================== Attributs ====================

    private Location position;

    // ==================== Constructeur ====================

    // Fait par Séréna
    public Structure(Location p_position) {
        this.position = p_position;
    }

    // ==================== Getters ====================

    // Fait par Séréna
    public Location getPosition() {
        return this.position;
    }

    // ==================== Méthodes ====================

    @Override
    public String toString() { // Théo
        return this.getClass().getSimpleName() + " " + this.position;
    }

    // ------------------------------------------------------------

    public boolean isReady() { // Théo
        return false;
    }

    // ==================== Méthodes abstraites ====================

    public abstract String getSymbol(); // Théo

    public abstract void menuProdsite(Farm farm, Scanner scanner); //Serena et emilie

}
