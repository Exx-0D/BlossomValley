package test;

import src.farm.Farmer;
import src.farm.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

/**
 * Teste la classe Farmer.
 *
 * @author Malak
 * @author Théo
 * @author Iterai
 */
public class TestFarmer { //Malak

    // ==================== Attributs ====================

    private Farmer farmer;

    // ==================== Initialisation ====================

    /**
     * Crée une nouvelle instance de Farmer avant chaque test, avec le nom « Michel » et un solde initial de 1000.
     *
     * @author Malak
     */
    @BeforeEach //Malak
    void init() {
        farmer = new Farmer("Michel", 1000);
    }

    // ==================== Tests ====================

    /**
     * Vérifie que la méthode getBalance retourne correctement le solde du fermier (1000, choisi pour les tests).
     *
     * @author Malak
     */
    @Test //Malak
    public void getBalance_Test() {
        assertEquals(1000, farmer.getBalance());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la méthode addBalance ajoute correctement 100 au solde initial du fermier (1000), pour obtenir 1100.
     *
     * @author Malak
     */
    @Test //Malak
    public void addBalance_Test() {
        farmer.addBalance(100);
        assertEquals(1100, farmer.getBalance());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la méthode subBalance retire correctement 100 du solde initial du fermier (1000), pour obtenir 900.
     *
     * @author Malak
     */
    @Test //Malak
    public void subBalance_Test() {
        farmer.subBalance(100);
        assertEquals(900, farmer.getBalance());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le fermier commence en (0, 0).
     *
     * @author Théo
     */
    @Test
    public void getPosition_Test() { // Théo
        assertEquals(0, farmer.getPosition().getXPos());
        assertEquals(0, farmer.getPosition().getYPos());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le fermier change de position.
     *
     * @author Théo
     */
    @Test
    public void move_Test() { // Théo
        farmer.move(new Location(3, 4));
        assertEquals(3, farmer.getPosition().getXPos());
        assertEquals(4, farmer.getPosition().getYPos());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que seule la dernière position compte après deux déplacements.
     *
     * @author Théo
     */
    @Test
    public void moveTwice_Test() { // Théo
        farmer.move(new Location(3, 4));
        farmer.move(new Location(7, 1));
        assertEquals(7, farmer.getPosition().getXPos());
        assertEquals(1, farmer.getPosition().getYPos());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'en fonction du prix, on peut ou on ne peut pas acheter.
     *
     * @author Iterai
     */
    @Test
    public void verifBalance_Test() { // Iterai
        assertTrue(farmer.verifBalance(500));
        assertFalse(farmer.verifBalance(5000));
    }

}
