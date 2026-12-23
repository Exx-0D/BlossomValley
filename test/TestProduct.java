package test;

import src.product.Product;
import src.product.type.CrType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestProduct { // Iterai

    // ==================== Attributs ====================

    private Product product;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        product = new Product(10, 5, CrType.WHEAT);
    }

    // ==================== Tests ====================

    @Test
    public void addQuantity_Test() { // Iterai
        product.addQuantity(3);
        assertEquals(8, product.getQuantity());
    }

    // ------------------------------------------------------------

    @Test
    public void getPrice_Test() { // Iterai
        assertEquals(10, product.getPrice());
    }

    // ------------------------------------------------------------

    @Test
    public void getQuantity_Test() { // Iterai
        assertEquals(5, product.getQuantity());
    }

    // ------------------------------------------------------------

    @Test
    public void getType_Test() { // Iterai
        assertEquals(CrType.WHEAT, product.getType());
    }

    // ------------------------------------------------------------

    @Test
    public void subQuantity_Test() { // Iterai
        product.subQuantity(2);
        assertEquals(3, product.getQuantity());
    }

}
