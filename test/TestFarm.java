package test;

import src.farm.Farm;
import src.farm.Farmer;
import src.farm.Location;
import src.product.Stock;
import src.product.type.CaType;
import src.space.prodsite.Cattle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class TestFarm { // Théo

    // ==================== Attributs ====================

    private Farm farm;
    private Cattle cattle;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        farm = new Farm(10, new Farmer("Michel", 1000), new Stock());
        cattle = new Cattle(new Location(2, 3), 10, 5, CaType.MILK);
    }

    // ==================== Tests ====================

    @Test
    public void getStructureListEmpty_Test() { // Théo
        assertEquals(0, farm.getStructureList().size());
    }

    // ------------------------------------------------------------

    @Test
    public void getStructureList_Test() { // Théo
        farm.addSpace(cattle);
        assertEquals(cattle, farm.getStructureList().get(0));
    }

    // ------------------------------------------------------------

    @Test
    public void isFreeEmpty_Test() { // Théo
        assertTrue(farm.isFree(2, 3));
    }

    // ------------------------------------------------------------

    @Test
    public void isFreeOccupied_Test() { // Théo
        farm.addSpace(cattle);
        assertFalse(farm.isFree(2, 3));
    }

    // ------------------------------------------------------------

    @Test
    public void isFreeNeighbour_Test() { // Théo
        farm.addSpace(cattle);
        assertTrue(farm.isFree(2, 4));
    }

}
