package src.space;

import src.farm.Location;
import src.farm.Farm;
import java.util.Scanner;

//Fait par Séréna
/**
 * Représente une structure placée dans la ferme.
 *
 * @author Séréna
 * @author Théo
 * @author Emilie
 */
public abstract class Structure {

    // ==================== Attributs ====================

    private Location position;

    // ==================== Constructeur ====================

    // Fait par Séréna
    /**
     * Initialise la position de la structure.
     *
     * @author Séréna
     * @param p_position la position
     */
    public Structure(Location p_position) {
        this.position = p_position;
    }

    // ==================== Getters ====================

    // Fait par Séréna
    /**
     * Renvoie la position enregistrée.
     *
     * @author Séréna
     * @return la position
     */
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

    /**
     * Définit le point d'entrée du menu d'une structure.
     *
     * @author Séréna
     * @author Emilie
     * @param farm la ferme du joueur
     * @param scanner la saisie
     */
    public abstract void menuProdsite(Farm farm, Scanner scanner); //Serena et emilie

}
