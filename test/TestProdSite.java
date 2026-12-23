package test;

import src.farm.Location;
import src.product.Stock;
import src.product.type.CaType;
import src.space.prodsite.Cattle;
import src.space.prodsite.ProdSite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Teste la classe ProdSite à travers un élevage.
 *
 * @author Théo
 */
public class TestProdSite { // Théo

    // ==================== Attributs ====================

    private Cattle cattle;
    private Stock stock;
    private Location position;

    // ==================== Initialisation ====================

    /**
     * Crée un élevage et un stock vide avant chaque test.
     *
     * @author Théo
     */
    @BeforeEach
    void init() {
        position = new Location(0, 0);
        cattle = new Cattle(position, 10, 5, CaType.MILK);
        stock = new Stock();
    }

    // ==================== Tests ====================

    /**
     * Vérifie le prix d'un site de production.
     *
     * @author Théo
     */
    @Test
    public void getPrice_Test() { // Théo
        assertEquals(100, ProdSite.getPrice());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie le temps de production.
     *
     * @author Théo
     */
    @Test
    public void getTproduction_Test() { // Théo
        assertEquals(10, cattle.getTproduction());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie la quantité produite.
     *
     * @author Théo
     */
    @Test
    public void getQproduction_Test() { // Théo
        assertEquals(5, cattle.getQproduction());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'on ne récolte rien si la production n'est pas prête.
     *
     * @author Théo
     */
    @Test
    public void collect_Test() { // Théo
        cattle.collect(stock);
        assertEquals(0, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la production est ajoutée au stock après la récolte.
     *
     * @author Théo
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void production_Test() throws InterruptedException { // Théo
        Cattle fastCattle = new Cattle(new Location(1, 1), 1, 5, CaType.MILK);
        fastCattle.startProduction(CaType.MILK);
        Thread.sleep(fastCattle.getTproduction() * 1000 + 500);
        fastCattle.collect(stock);
        assertEquals(5, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie la position du site.
     *
     * @author Théo
     */
    @Test
    public void getPosition_Test() { // Théo
        assertEquals(position, cattle.getPosition());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie le type de produit du site.
     *
     * @author Théo
     */
    @Test
    public void getType_Test() { // Théo
        assertEquals(CaType.MILK, cattle.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'une même production ne peut pas être récoltée deux fois.
     *
     * @author Théo
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void collectTwice_Test() throws InterruptedException { // Théo
        Cattle fastCattle = new Cattle(new Location(1, 1), 1, 5, CaType.MILK);
        fastCattle.startProduction(CaType.MILK);
        Thread.sleep(fastCattle.getTproduction() * 1000 + 500);
        fastCattle.collect(stock);
        fastCattle.collect(stock);
        assertEquals(5, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le site est prêt seulement quand la production est finie.
     *
     * @author Théo
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void isReady_Test() throws InterruptedException { // Théo
        Cattle fastCattle = new Cattle(new Location(1, 1), 1, 5, CaType.MILK);
        assertEquals(false, fastCattle.isReady());
        fastCattle.startProduction(CaType.MILK);
        Thread.sleep(fastCattle.getTproduction() * 1000 + 500);
        assertEquals(true, fastCattle.isReady());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie le texte du site : nom, type et position.
     *
     * @author Théo
     */
    @Test
    public void toString_Test() { // Théo
        assertEquals("Cattle : MILK (0, 0)", cattle.toString());
    }

}
