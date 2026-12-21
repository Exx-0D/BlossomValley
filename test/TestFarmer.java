package test;

import src.farm.Farmer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestFarmer {

    // ==================== Attributs ====================

    private Farmer farmer;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        farmer = new Farmer("Michel", 1000);
    }

    // ==================== Tests ====================

    @Test
    public void getBalance_Test() {
        assertEquals(1000, farmer.getBalance());
    }

    // ------------------------------------------------------------

    @Test
    public void addBalance_Test() {
        farmer.addBalance(100);
        assertEquals(1100, farmer.getBalance());
    }

    // ------------------------------------------------------------

    @Test
    public void subBalance_Test() {
        farmer.subBalance(100);
        assertEquals(900, farmer.getBalance());
    }

}
