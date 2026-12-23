package test;

import src.farm.Location;
import src.product.type.CrType;
import src.space.prodsite.Cultivation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

public class TestCultivation { // Emilie

    // ==================== Attributs ====================

    private Cultivation cultivation;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        cultivation = new Cultivation(new Location(0, 0), 10, 5);
    }

    // ==================== Tests ====================

    @Test
    public void getTypeBeforePlant_Test() { // Emilie - rien n'est planté : le type vaut null
        assertNull(cultivation.getType());
    }

    // ------------------------------------------------------------

    @Test
    public void getTypeAfterPlant_Test() { // Emilie - le joueur tape "3" => blé
        cultivation.plant(new Scanner("3\n"));
        assertEquals(CrType.WHEAT, cultivation.getType());
    }

}
