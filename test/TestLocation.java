package test;

import src.farm.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste la classe Location.
 *
 * @author Iterai
 */
public class TestLocation { // Iterai

    // ==================== Attributs ====================

    private Location location;

    // ==================== Initialisation ====================

    /**
     * Crée une position (10, 20) avant chaque test.
     *
     * @author Iterai
     */
    @BeforeEach
    void init() {
        location = new Location(10, 20);
    }

    // ==================== Tests ====================

    /**
     * Vérifie que la position x renvoyée est bien égale à celle attendue.
     *
     * @author Iterai
     */
    @Test
    public void getXPos_Test() { // Iterai
        assertEquals(10, location.getXPos());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la position y renvoyée est bien égale à celle attendue.
     *
     * @author Iterai
     */
    @Test
    public void getYPos_Test() { // Iterai
        assertEquals(20, location.getYPos());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la position x modifiée est bien égale à celle attendue.
     *
     * @author Iterai
     */
    @Test
    public void setXPos_Test() { // Iterai
        location.setXPos(30);
        assertEquals(30, location.getXPos());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la position y modifiée est bien égale à celle attendue.
     *
     * @author Iterai
     */
    @Test
    public void setYPos_Test() { // Iterai
        location.setYPos(40);
        assertEquals(40, location.getYPos());
    }

}
