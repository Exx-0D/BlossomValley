package test;

import src.product.Stock;
import src.product.type.PType;
import src.product.type.CaType;
import src.product.type.CrType;
import src.product.type.BuType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste la classe Stock.
 *
 * @author Théo
 * @author Séréna
 */
public class TestStock { // Théo

    // ==================== Attributs ====================

    private Stock stock;

    // ==================== Initialisation ====================

    /**
     * Crée un stock vide avant chaque test.
     *
     * @author Théo
     */
    @BeforeEach
    void init() {
        stock = new Stock();
    }

    // ==================== Tests ====================

    /**
     * Vérifie que toutes les quantités sont à 0 au départ.
     *
     * @author Théo
     */
    @Test
    public void constructor_Test() { // Théo
        for (PType type : stock.getTypes()) {
            assertEquals(0, stock.getQuantity(type));
        }
    }

    // ------------------------------------------------------------

    /**
     * Vérifie l'ajout d'une quantité au stock.
     *
     * @author Théo
     */
    @Test
    public void addStock_Test() { // Théo
        stock.addStock(CaType.MILK, 5);
        assertEquals(5, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie le retrait d'une quantité du stock.
     *
     * @author Théo
     */
    @Test
    public void subStock_Test() { // Théo
        stock.addStock(CrType.WHEAT, 5);
        stock.subStock(CrType.WHEAT, 2);
        assertEquals(3, stock.getQuantity(CrType.WHEAT));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le stock contient les 9 types de produits.
     *
     * @author Théo
     */
    @Test
    public void getTypes_Test() { // Théo
        assertEquals(9, stock.getTypes().size());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le produit obtenu a le bon type.
     *
     * @author Théo
     */
    @Test
    public void getProduct_Test() { // Théo
        assertEquals(CaType.EGGS, stock.getProduct(CaType.EGGS).getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que deux ajouts se cumulent.
     *
     * @author Théo
     */
    @Test
    public void addStockTwice_Test() { // Théo
        stock.addStock(CaType.MILK, 5);
        stock.addStock(CaType.MILK, 3);
        assertEquals(8, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'on peut retirer tout le stock d'un produit.
     *
     * @author Théo
     */
    @Test
    public void subStockToZero_Test() { // Théo
        stock.addStock(CrType.WHEAT, 4);
        stock.subStock(CrType.WHEAT, 4);
        assertEquals(0, stock.getQuantity(CrType.WHEAT));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le stock ne change pas si on retire plus que la quantité disponible.
     *
     * @author Théo
     */
    @Test
    public void subStockTooMuch_Test() { // Théo
        stock.addStock(CrType.WHEAT, 3);
        stock.subStock(CrType.WHEAT, 5);
        assertEquals(3, stock.getQuantity(CrType.WHEAT));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie le type du produit pour un BuType et un CrType.
     *
     * @author Théo
     */
    @Test
    public void getProductAllTypes_Test() { // Théo
        assertEquals(BuType.FLOUR, stock.getProduct(BuType.FLOUR).getType());
        assertEquals(CrType.CORN, stock.getProduct(CrType.CORN).getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la quantité de blé passe de zéro à trois après un ajout.
     *
     * @author Séréna
     */
    @Test
    public void getQuantity_Test() { // Séréna
        Stock stock = new Stock();

        // Un stock neuf contient zéro unité de blé.
        assertEquals(0, stock.getQuantity(CrType.WHEAT));

        stock.addStock(CrType.WHEAT, 3);

        // Le getter renvoie la quantité ajoutée.
        assertEquals(3, stock.getQuantity(CrType.WHEAT));
    }

}
