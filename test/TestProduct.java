package test;

import src.product.Product;
import src.product.type.CrType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste la classe Product.
 *
 * @author Iterai
 */
public class TestProduct { // Iterai

    // ==================== Attributs ====================

    private Product product;

    // ==================== Initialisation ====================

    /**
     * Crée un produit avant chaque test : du blé au prix de 10, en quantité 5.
     *
     * @author Iterai
     */
    @BeforeEach
    void init() {
        product = new Product(10, 5, CrType.WHEAT);
    }

    // ==================== Tests ====================

    /**
     * Ajoute une quantité et vérifie que le résultat est égal à la valeur attendue.
     *
     * @author Iterai
     */
    @Test
    public void addQuantity_Test() { // Iterai
        product.addQuantity(3);
        assertEquals(8, product.getQuantity());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le prix retourné est égal à la valeur attendue.
     *
     * @author Iterai
     */
    @Test
    public void getPrice_Test() { // Iterai
        assertEquals(10, product.getPrice());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la quantité retournée est égale à la valeur attendue.
     *
     * @author Iterai
     */
    @Test
    public void getQuantity_Test() { // Iterai
        assertEquals(5, product.getQuantity());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le type retourné est égal à la valeur attendue.
     *
     * @author Iterai
     */
    @Test
    public void getType_Test() { // Iterai
        assertEquals(CrType.WHEAT, product.getType());
    }

    // ------------------------------------------------------------

    /**
     * Supprime une quantité et vérifie que le résultat est égal à la valeur attendue.
     *
     * @author Iterai
     */
    @Test
    public void subQuantity_Test() { // Iterai
        product.subQuantity(2);
        assertEquals(3, product.getQuantity());
    }

}
