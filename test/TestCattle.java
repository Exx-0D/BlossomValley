package test;

import src.farm.Location;
import src.product.Stock;
import src.product.type.CaType;
import src.space.prodsite.Cattle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestCattle { // Ambre

    // ==================== Attributs ====================

    private Cattle cow;
    private Cattle chicken;
    private Cattle sheep;
    private Cattle fastCow;
    private Stock stock;
    private Location position;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        position = new Location(2, 3);
        cow = new Cattle(position, 10, 5, CaType.MILK);
        chicken = new Cattle(new Location(0, 0), 10, 5, CaType.EGGS);
        sheep = new Cattle(new Location(1, 1), 10, 5, CaType.WOOL);
        fastCow = new Cattle(new Location(4, 4), 1, 5, CaType.MILK); // production en 1 seconde pour ne pas attendre
        stock = new Stock();
    }

    // ==================== Tests ====================

    @Test
    public void constructor_Test() { // (ambre) le constructeur garde la position, le temps, la quantité et le type
        assertEquals(position, cow.getPosition());
        assertEquals(10, cow.getTproduction());
        assertEquals(5, cow.getQproduction());
        assertEquals(CaType.MILK, cow.getType());
    }

    // ------------------------------------------------------------

    @Test
    public void getTypeMilk_Test() { // Ambre  (vache type MILK)
        assertEquals(CaType.MILK, cow.getType());
    }

    // ------------------------------------------------------------

    @Test
    public void getTypeEggs_Test() { // Ambre (poule type EGGS)
        assertEquals(CaType.EGGS, chicken.getType());
    }

    // ------------------------------------------------------------

    @Test
    public void getTypeWool_Test() { // Ambre (mouton a le type WOOL)
        assertEquals(CaType.WOOL, sheep.getType());
    }

    // ------------------------------------------------------------
    // "throws InterruptedException" dit a Java : "cette méthode peut lancer cette exception, ne t'en occupe pas" JUnit marque alors le test en échec si ca arrive
    @Test
    public void production_Test() throws InterruptedException { // (Ambre) production puis collect donne du lait
        fastCow.startProduction(CaType.MILK); //lance pro
        Thread.sleep(fastCow.getTproduction() * 1000 + 500); //on attend fin timer:production
        fastCow.collect(stock); // on collect
        assertEquals(5, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    @Test
    public void startProductionTwice_Test() throws InterruptedException { // (Ambre) deux startProduction ne donnent qu'une production
        fastCow.startProduction(CaType.MILK);
        Thread.sleep(fastCow.getTproduction() * 1000 + 500);
        fastCow.startProduction(CaType.MILK); // le 2e est ignoré car la vache est deja en production (feedStatus)
        fastCow.collect(stock);
        assertEquals(5, stock.getQuantity(CaType.MILK));
        Thread.sleep(fastCow.getTproduction() * 1000 + 500);
        fastCow.collect(stock);
        assertEquals(5, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    @Test
    public void resetStatus_Test() throws InterruptedException { // Emilie - resetStatus seul permet de relancer une production
        fastCow.startProduction(CaType.MILK); // feedStatus = true
        Thread.sleep(fastCow.getTproduction() * 1000 + 500);

        fastCow.resetStatus(); // feedStatus = false : sans cet appel, le 2e startProduction serait ignoré
        fastCow.startProduction(CaType.MILK); // lance un 2e timer
        fastCow.collect(stock); // récolte du 1er cycle
        assertEquals(5, stock.getQuantity(CaType.MILK));

        Thread.sleep(fastCow.getTproduction() * 1000 + 500); // fin du 2e timer
        fastCow.collect(stock); // récolte du 2e cycle
        assertEquals(10, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie le statut de l'élevage : pas nourri, en cours, puis prêt.
     *
     * @author Théo
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void getStatus_Test() throws InterruptedException { // Théo
        assertEquals("not fed", fastCow.getStatus());
        fastCow.startProduction(CaType.MILK);
        assertEquals("production in progress", fastCow.getStatus());
        Thread.sleep(fastCow.getTproduction() * 1000 + 500);
        assertEquals("READY! You can harvest", fastCow.getStatus());
    }

}
