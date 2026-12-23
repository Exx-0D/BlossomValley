package test;

import src.farm.Location;
import src.product.Stock;
import src.product.type.BuType;
import src.product.type.CaType;
import src.product.type.CrType;
import src.space.prodsite.Building;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Test JUnit de Building : type de production, ingrédient nécessaire et production.
 *
 * @author Emilie
 * @author Séréna
 * @author Ambre
 * @author Théo
 */
public class TestBuilding { // Emilie

    // ==================== Attributs ====================

    private Building mill;
    private Building cheeseFact;
    private Building weavingFact;
    private Building fastMill;
    private Stock stock;

    // ==================== Initialisation ====================

    /**
     * Initialise avant chaque test : deux moulins, dont un qui produit plus vite pour les tests, une fromagerie, un atelier de tissage et un stock vide.
     *
     * @author Emilie
     */
    @BeforeEach
    void init() {
        mill = new Building(new Location(0, 0), 10, 5, BuType.FLOUR);
        cheeseFact = new Building(new Location(1, 1), 15, 5, BuType.CHEESE);
        weavingFact = new Building(new Location(2, 2), 20, 5, BuType.FABRIC);
        fastMill = new Building(new Location(3, 3), 1, 5, BuType.FLOUR); // production en 1 seconde pour pas attendre
        stock = new Stock();
    }

    // ==================== Tests ====================

    /**
     * Vérifie que getType renvoie FLOUR pour le moulin.
     *
     * @author Emilie
     */
    @Test
    public void getTypeFlour_Test() { // Emilie
        assertEquals(BuType.FLOUR, mill.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que getType renvoie CHEESE pour la fromagerie.
     *
     * @author Emilie
     */
    @Test
    public void getTypeCheese_Test() { // Emilie
        assertEquals(BuType.CHEESE, cheeseFact.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que getType renvoie FABRIC pour le métier à tisser.
     *
     * @author Emilie
     */
    @Test
    public void getTypeFabric_Test() { // Emilie
        assertEquals(BuType.FABRIC, weavingFact.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le moulin a besoin de blé (WHEAT).
     *
     * @author Emilie
     */
    @Test
    public void getIngredientFlour_Test() { // Emilie - le moulin a besoin de blé
        assertEquals(CrType.WHEAT, mill.getIngredient());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la fromagerie a besoin de lait (MILK).
     *
     * @author Emilie
     */
    @Test
    public void getIngredientCheese_Test() { // Emilie - la fromagerie a besoin de lait
        assertEquals(CaType.MILK, cheeseFact.getIngredient());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le métier à tisser a besoin de laine (WOOL).
     *
     * @author Emilie
     */
    @Test
    public void getIngredientFabric_Test() { // Emilie - le métier à tisser a besoin de laine
        assertEquals(CaType.WOOL, weavingFact.getIngredient());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que readyProd renvoie false sans blé, puis true après un ajout.
     *
     * @author Séréna
     */
    @Test
    public void readyProdAvecBle_Test() { // Séréna
        Building moulin = new Building(new Location(1, 1), 1, 2, BuType.FLOUR);
        Stock stock = new Stock();

        // Le moulin a besoin d'au moins une unité de blé.
        assertEquals(false, moulin.readyProd(CrType.WHEAT, stock));

        stock.addStock(CrType.WHEAT, 1);

        assertEquals(true, moulin.readyProd(CrType.WHEAT, stock));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la récolte ajoute deux unités de farine au stock.
     *
     * @author Séréna
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void collectFarine_Test() throws InterruptedException { // Séréna
        Building moulin = new Building(new Location(1, 1), 1, 2, BuType.FLOUR);
        Stock stock = new Stock();

        assertEquals(0, stock.getQuantity(BuType.FLOUR));

        // Le cycle dure une seconde. On attend avant la récolte.
        moulin.startProduction(BuType.FLOUR);
        Thread.sleep(moulin.getTproduction() * 1000 + 500);
        moulin.collect(stock);

        assertEquals(2, stock.getQuantity(BuType.FLOUR));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'une relance avant la première récolte ne donne pas une seconde production.
     *
     * @author Séréna
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void doubleLancementFarine_Test() throws InterruptedException { // Séréna
        Building moulin = new Building(new Location(1, 1), 1, 2, BuType.FLOUR);
        Stock stock = new Stock();

        moulin.startProduction(BuType.FLOUR);
        Thread.sleep(moulin.getTproduction() * 1000 + 500);

        // Tente de relancer alors que la première production attend sa récolte.
        moulin.startProduction(BuType.FLOUR);
        moulin.collect(stock);

        assertEquals(2, stock.getQuantity(BuType.FLOUR));

        // Si un deuxième cycle avait été lancé, il serait prêt après cette attente.
        Thread.sleep(moulin.getTproduction() * 1000 + 500);
        moulin.collect(stock);

        assertEquals(2, stock.getQuantity(BuType.FLOUR));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'une nouvelle production est possible après le reset du statut (donc on passe de 5 à 10 FLOUR).
     *
     * @author Ambre
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void resetStatus_Test() throws InterruptedException { // Ambre (nouvelle production est possible après récolte)
        fastMill.startProduction(BuType.FLOUR);
        Thread.sleep(fastMill.getTproduction() * 1000 + 500);
        fastMill.collect(stock); // collect appelle resetStatus
        assertEquals(5, stock.getQuantity(BuType.FLOUR));

        fastMill.startProduction(BuType.FLOUR); // sans resetStatus, ce 2e lancement serait ignoré
        Thread.sleep(fastMill.getTproduction() * 1000 + 500);
        fastMill.collect(stock);
        assertEquals(10, stock.getQuantity(BuType.FLOUR));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie le statut du bâtiment : pas lancé, en cours, puis prêt.
     *
     * @author Théo
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void getStatus_Test() throws InterruptedException { // Théo
        assertEquals("not started, needs 1 WHEAT", fastMill.getStatus());
        fastMill.startProduction(BuType.FLOUR);
        assertEquals("production in progress", fastMill.getStatus());
        Thread.sleep(fastMill.getTproduction() * 1000 + 500);
        assertEquals("READY! You can harvest", fastMill.getStatus());
    }

}
