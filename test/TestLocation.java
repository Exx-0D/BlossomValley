package test;

import src.farm.Location;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestLocation { // Iterai

    // ==================== Attributs ====================

    private Location location;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        location = new Location(10, 20);
    }

    // ==================== Tests ====================

    @Test
    public void getXPos_Test() { // Iterai
        assertEquals(10, location.getXPos());
    }

    // ------------------------------------------------------------

    @Test
    public void getYPos_Test() { // Iterai
        assertEquals(20, location.getYPos());
    }

    // ------------------------------------------------------------

    @Test
    public void setXPos_Test() { // Iterai
        location.setXPos(30);
        assertEquals(30, location.getXPos());
    }

    // ------------------------------------------------------------

    @Test
    public void setYPos_Test() { // Iterai
        location.setYPos(40);
        assertEquals(40, location.getYPos());
    }

}
