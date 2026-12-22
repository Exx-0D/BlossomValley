package test;

import src.farm.Location;
import src.product.Stock;
import src.product.type.CaType;
import src.space.prodsite.Cattle;
import src.space.prodsite.ProdSite;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestProdSite { // Théo

    // ==================== Attributs ====================

    private Cattle cattle;
    private Stock stock;
    private Location position;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        position = new Location(0, 0);
        cattle = new Cattle(position, 10, 5, CaType.MILK);
        stock = new Stock();
    }

    // ==================== Tests ====================

    @Test
    public void getPrice_Test() { // Théo
        assertEquals(100, ProdSite.getPrice());
    }

    // ------------------------------------------------------------

    @Test
    public void getTproduction_Test() { // Théo
        assertEquals(10, cattle.getTproduction());
    }

    // ------------------------------------------------------------

    @Test
    public void getQproduction_Test() { // Théo
        assertEquals(5, cattle.getQproduction());
    }

    // ------------------------------------------------------------

    @Test
    public void collect_Test() { // Théo
        cattle.collect(stock);
        assertEquals(0, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    @Test
    public void production_Test() throws InterruptedException { // Théo
        Cattle fastCattle = new Cattle(new Location(1, 1), 1, 5, CaType.MILK);
        fastCattle.startProduction(CaType.MILK);
        Thread.sleep(fastCattle.getTproduction() * 1000 + 500);
        fastCattle.collect(stock);
        assertEquals(5, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    @Test
    public void getPosition_Test() { // Théo
        assertEquals(position, cattle.getPosition());
    }

    // ------------------------------------------------------------

    @Test
    public void getType_Test() { // Théo
        assertEquals(CaType.MILK, cattle.getType());
    }

    // ------------------------------------------------------------

    @Test
    public void collectTwice_Test() throws InterruptedException { // Théo
        Cattle fastCattle = new Cattle(new Location(1, 1), 1, 5, CaType.MILK);
        fastCattle.startProduction(CaType.MILK);
        Thread.sleep(fastCattle.getTproduction() * 1000 + 500);
        fastCattle.collect(stock);
        fastCattle.collect(stock);
        assertEquals(5, stock.getQuantity(CaType.MILK));
    }

}
