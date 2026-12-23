package test;

import src.farm.Farmer;
import src.farm.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class TestFarmer { //Malak

    // ==================== Attributs ====================

    private Farmer farmer;

    // ==================== Initialisation ====================

    @BeforeEach //Malak
    void init() {
        farmer = new Farmer("Michel", 1000);
    }

    // ==================== Tests ====================

    @Test //Malak
    public void getBalance_Test() {
        assertEquals(1000, farmer.getBalance());
    }

    // ------------------------------------------------------------

    @Test //Malak
    public void addBalance_Test() {
        farmer.addBalance(100);
        assertEquals(1100, farmer.getBalance());
    }

    // ------------------------------------------------------------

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

    @Test
    public void verifBalance_Test() { // Ite
        assertTrue(farmer.verifBalance(500));
        assertFalse(farmer.verifBalance(5000));
    }

}
