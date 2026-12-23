package test;

import src.farm.Location;
import src.product.Stock;
import src.product.type.CaType;
import src.space.prodsite.Cattle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test JUnit de Cattle : constructeur, type de production et production.
 *
 * @author Ambre
 * @author Emilie
 * @author Théo
 */
public class TestCattle { // Ambre

    // ==================== Attributs ====================

    private Cattle cow;
    private Cattle chicken;
    private Cattle sheep;
    private Cattle fastCow;
    private Stock stock;
    private Location position;

    // ==================== Initialisation ====================

    /**
     * Initialise avant chaque test : deux vaches, dont une qui produit plus vite pour les tests, une poule, un mouton et un stock vide.
     *
     * @author Ambre
     */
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

    /**
     * Vérifie que le constructeur garde la position, le temps, la quantité et le type définis.
     *
     * @author Ambre
     */
    @Test
    public void constructor_Test() { // (ambre) le constructeur garde la position, le temps, la quantité et le type
        assertEquals(position, cow.getPosition());
        assertEquals(10, cow.getTproduction());
        assertEquals(5, cow.getQproduction());
        assertEquals(CaType.MILK, cow.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la vache a le type MILK.
     *
     * @author Ambre
     */
    @Test
    public void getTypeMilk_Test() { // Ambre  (vache type MILK)
        assertEquals(CaType.MILK, cow.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la poule a le type EGGS.
     *
     * @author Ambre
     */
    @Test
    public void getTypeEggs_Test() { // Ambre (poule type EGGS)
        assertEquals(CaType.EGGS, chicken.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le mouton a le type WOOL.
     *
     * @author Ambre
     */
    @Test
    public void getTypeWool_Test() { // Ambre (mouton a le type WOOL)
        assertEquals(CaType.WOOL, sheep.getType());
    }

    // ------------------------------------------------------------
    // "throws InterruptedException" dit à Java : "cette méthode peut lancer cette exception, ne t'en occupe pas". JUnit marque alors le test en échec si ça arrive
    /**
     * Lance la production, attend la fin du timer, récolte, puis vérifie qu'il y a bien 5 MILK produits et stockés dans le stock.
     *
     * @author Ambre
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void production_Test() throws InterruptedException { // (Ambre) production puis collect donne du lait
        fastCow.startProduction(CaType.MILK); //lance la production
        Thread.sleep(fastCow.getTproduction() * 1000 + 500); //on attend la fin du timer de production
        fastCow.collect(stock); // on récolte
        assertEquals(5, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'un deuxième startProduction avant la récolte est ignoré.
     *
     * @author Ambre
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void startProductionTwice_Test() throws InterruptedException { // (Ambre) deux startProduction ne donnent qu'une production
        fastCow.startProduction(CaType.MILK);
        Thread.sleep(fastCow.getTproduction() * 1000 + 500);
        fastCow.startProduction(CaType.MILK); // le 2e est ignoré car la vache est déjà en production (feedStatus)
        fastCow.collect(stock);
        assertEquals(5, stock.getQuantity(CaType.MILK));
        Thread.sleep(fastCow.getTproduction() * 1000 + 500);
        fastCow.collect(stock);
        assertEquals(5, stock.getQuantity(CaType.MILK));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que resetStatus permet de relancer une production : deux cycles donnent 5 puis 10 unités de lait.
     *
     * @author Emilie
     * @throws InterruptedException si l'attente est interrompue
     */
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
