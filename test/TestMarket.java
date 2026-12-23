package test;

import src.farm.Location;
import src.space.Market;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test JUnit de Market : constructeur, position et toString.
 *
 * @author Ambre
 */
public class TestMarket { // Ambre

    // ==================== Attributs ====================

    private Market market;
    private Location position;

    // ==================== Initialisation ====================

    /**
     * Crée avant chaque test un marché sur la ferme en (9, 9).
     *
     * @author Ambre
     */
    @BeforeEach
    void init() {
        position = new Location(9, 9);
        market = new Market(position);
    }

    // ==================== Tests ====================

    /**
     * Vérifie que le constructeur garde les coordonnées données (9, 9).
     *
     * @author Ambre
     */
    @Test
    public void constructor_Test() { // (Ambre)constructeur garde les coordonnées (9, 9) du marché
        assertEquals(9, market.getPosition().getXPos());
        assertEquals(9, market.getPosition().getYPos());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que getPosition renvoie bien la position donnée (9, 9).
     *
     * @author Ambre
     */
    @Test
    public void getPosition_Test() { // Ambre (getPosition renvoie la position donnée au constructeur)
        assertEquals(position, market.getPosition());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que toString renvoie bien le marché et sa position : Market (9, 9).
     *
     * @author Ambre
     */
    @Test
    public void toString_Test() { // Ambre (toString de Structure doit donner : nom + position)
        assertEquals("Market (9, 9)", market.toString());
    }

}
