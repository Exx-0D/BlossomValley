package test;

import src.farm.Farm;
import src.farm.Farmer;
import src.farm.Location;
import src.product.Stock;
import src.product.type.CrType;
import src.space.Market;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test JUnit de Market : constructeur, position, toString, achat et vente.
 *
 * @author Ambre
 * @author Emilie
 */
public class TestMarket { // Ambre

    // ==================== Attributs ====================

    private Market market;
    private Location position;
    private Stock stock;
    private Farmer farmer;
    private Farm farm;
    // Emilie - ajout stock, farmer et farm

    // ==================== Initialisation ====================

    /**
     * Crée avant chaque test un marché en (9, 9), un stock, un fermier et une ferme.
     *
     * @author Ambre
     * @author Emilie
     */
    @BeforeEach
    void init() {
        position = new Location(9, 9);
        market = new Market(position);
        stock = new Stock();
        farmer = new Farmer("Test", 200);
        farm = new Farm(10, farmer, stock);
        // Emilie - ajout stock, farmer et farm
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

    // ------------------------------------------------------------

    /**
     * Vérifie qu'un achat réussi débite 100 pièces et occupe la case (2, 3).
     *
     * @author Emilie
     */
    @Test
    public void achatReussi_Test() { // Emilie (achat d'un site de culture)
        market.buyFreeProdSite(farm, new Scanner("4\n2\n3\n"));

        assertEquals(100, farmer.getBalance());
        assertFalse(farm.isFree(2, 3));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que rien n'est acheté si le fermier n'a que 50 pièces.
     *
     * @author Emilie
     */
    @Test
    public void achatPasAssezArgent_Test() { // Emilie (achat refusé, pas assez d'argent)
        Farmer pauvre = new Farmer("Pauvre", 50);
        Farm fermePauvre = new Farm(10, pauvre, stock);

        market.buyFreeProdSite(fermePauvre, new Scanner("4\n2\n3\n"));

        assertEquals(50, pauvre.getBalance());
        assertTrue(fermePauvre.isFree(2, 3));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la vente de 3 blés retire le stock et ajoute 15 pièces.
     *
     * @author Emilie
     */
    @Test
    public void venteReussie_Test() { // Emilie (vente de 3 blés)
        stock.addStock(CrType.WHEAT, 5);

        market.sellProduct(farm, stock.getProduct(CrType.WHEAT), 3);

        assertEquals(2, stock.getQuantity(CrType.WHEAT));
        assertEquals(215, farmer.getBalance());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que rien ne change si on vend plus de blé que le stock n'en contient.
     *
     * @author Emilie
     */
    @Test
    public void venteStockInsuffisant_Test() { // Emilie (vente refusée, stock insuffisant)
        stock.addStock(CrType.WHEAT, 5);

        market.sellProduct(farm, stock.getProduct(CrType.WHEAT), 10);

        assertEquals(5, stock.getQuantity(CrType.WHEAT));
        assertEquals(200, farmer.getBalance());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'on ne peut pas acheter un site sur une case occupée.
     *
     * @author Emilie
     */
    @Test
    public void achatCaseOccupee_Test() { // Emilie (achat refusé, case du marché)
        farm.addSpace(market);

        market.buyFreeProdSite(farm, new Scanner("4\n9\n9\n"));

        assertEquals(200, farmer.getBalance());
        assertEquals(1, farm.getStructureList().size());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'une quantité négative ne change ni le stock ni le solde.
     *
     * @author Emilie
     */
    @Test
    public void venteQuantiteNegative_Test() { // Emilie (vente refusée, quantité négative)
        stock.addStock(CrType.WHEAT, 5);

        market.sellProduct(farm, stock.getProduct(CrType.WHEAT), -2);

        assertEquals(5, stock.getQuantity(CrType.WHEAT));
        assertEquals(200, farmer.getBalance());
    }

}
