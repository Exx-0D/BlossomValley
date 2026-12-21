package test;

import src.farm.Location;
import src.product.type.BuType;
import src.product.type.CaType;
import src.product.type.CrType;
import src.space.prodsite.Building;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestBuilding { // Emilie

    // ==================== Attributs ====================

    private Building mill;
    private Building cheeseFact;
    private Building weavingFact;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        mill = new Building(new Location(0, 0), 10, 5, BuType.FLOUR);
        cheeseFact = new Building(new Location(1, 1), 15, 3, BuType.CHEESE);
        weavingFact = new Building(new Location(2, 2), 20, 2, BuType.FABRIC);
    }

    // ==================== Tests ====================

    @Test
    public void getTypeFlour_Test() { // Emilie
        assertEquals(BuType.FLOUR, mill.getType());
    }

    // ------------------------------------------------------------

    @Test
    public void getTypeCheese_Test() { // Emilie
        assertEquals(BuType.CHEESE, cheeseFact.getType());
    }

    // ------------------------------------------------------------

    @Test
    public void getTypeFabric_Test() { // Emilie
        assertEquals(BuType.FABRIC, weavingFact.getType());
    }

    // ------------------------------------------------------------

    @Test
    public void getIngredientFlour_Test() { // Emilie - le moulin a besoin de blé
        assertEquals(CrType.WHEAT, mill.getIngredient());
    }

    // ------------------------------------------------------------

    @Test
    public void getIngredientCheese_Test() { // Emilie - la fromagerie a besoin de lait
        assertEquals(CaType.MILK, cheeseFact.getIngredient());
    }

    // ------------------------------------------------------------

    @Test
    public void getIngredientFabric_Test() { // Emilie - le métier à tisser a besoin de laine
        assertEquals(CaType.WOOL, weavingFact.getIngredient());
    }

}
