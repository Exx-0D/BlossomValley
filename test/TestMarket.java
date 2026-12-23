package test;

import src.farm.Location;
import src.space.Market;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestMarket { // Ambre

    // ==================== Attributs ====================

    private Market market;
    private Location position;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        position = new Location(9, 9);
        market = new Market(position);
    }

    // ==================== Tests ====================

    @Test
    public void constructor_Test() { // (Ambre)constructeur garde les coordonnées (9, 9) du marché
        assertEquals(9, market.getPosition().getXPos());
        assertEquals(9, market.getPosition().getYPos());
    }

    // ------------------------------------------------------------

    @Test
    public void getPosition_Test() { // Ambre (getPosition renvoie la position donnée au constructeur)
        assertEquals(position, market.getPosition());
    }

    // ------------------------------------------------------------

    @Test
    public void toString_Test() { // Ambre (toString de Structure doit donner : nom + position)
        assertEquals("Market (9, 9)", market.toString());
    }

}
