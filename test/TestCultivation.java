package test;

import src.farm.Location;
import src.product.Stock;
import src.product.type.CrType;
import src.space.prodsite.Cultivation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * Test JUnit de Cultivation : plantation, type de culture et production.
 *
 * @author Emilie
 * @author Malak
 * @author Iterai
 * @author Séréna
 * @author Théo
 */
public class TestCultivation { // Emilie

    // ==================== Attributs ====================

    private Cultivation cultivation;
    private Stock stock;

    // ==================== Initialisation ====================

    /**
     * Initialise avant chaque test : une parcelle sans culture et un stock vide.
     *
     * @author Emilie
     */
    @BeforeEach
    void init() {
        cultivation = new Cultivation(new Location(2, 3), 1, 5);
        stock = new Stock();
    }

    // ==================== Tests ====================

    /**
     * Vérifie que getType vaut null tant que rien n'est planté.
     *
     * @author Emilie
     */
    @Test
    public void getTypeBeforePlant_Test() { // Emilie - rien n'est planté : le type vaut null
        assertNull(cultivation.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que getType renvoie WHEAT après avoir planté du blé (choix 3).
     *
     * @author Emilie
     */
    @Test
    public void getTypeAfterPlant_Test() { // Emilie - le joueur tape "3" => blé
        cultivation.plant(new Scanner("3\n"));
        assertEquals(CrType.WHEAT, cultivation.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la parcelle est de nouveau vide après la récolte et qu'on peut y replanter.
     *
     * @author Malak
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void resetStatus_Test() throws InterruptedException { // Malak
        assertNotNull(cultivation);
        assertNotNull(stock);
        cultivation.plant(new Scanner("1\n")); //on plante du maïs
        cultivation.startProduction(CrType.CORN); //on lance la production
        Thread.sleep(cultivation.getTproduction() * 1000 + 500);
        cultivation.collect(stock);//appelle resetStatus
        assertEquals("Cultivation : not planted (2, 3)", cultivation.toString());
        cultivation.plant(new Scanner("2\n")); //on plante des carottes pour voir si plantStatus a été reset
        assertEquals(CrType.CARROTS, cultivation.getType()); //on vérifie qu'on a bien des carottes
        cultivation.startProduction(CrType.CARROTS);
        Thread.sleep(cultivation.getTproduction() * 1000 + 500);
        cultivation.collect(stock);
        assertEquals(5, stock.getQuantity(CrType.CARROTS));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la production ne se lance pas si rien n'est planté.
     *
     * @author Iterai
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void startProductionSansPlantation_Test() throws InterruptedException { // Iterai
        cultivation.startProduction(CrType.WHEAT);
        Thread.sleep(cultivation.getTproduction() * 1000 + 500);
        assertFalse(cultivation.isReady());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'un choix invalide laisse la parcelle sans culture.
     *
     * @author Séréna
     */
    @Test
    public void planterChoixInvalide_Test() { // Séréna
        Cultivation parcelle = new Cultivation(new Location(1, 1), 1, 2);

        // Le choix 9 ne correspond à aucune culture du menu.
        Scanner scanner = new Scanner("9\n");
        parcelle.plant(scanner);
        scanner.close();

        // La parcelle est neuve et doit rester sans culture.
        assertEquals(null, parcelle.getType());
        assertEquals("Cultivation : not planted (1, 1)", parcelle.toString());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que le choix 1 plante du maïs.
     *
     * @author Séréna
     */
    @Test
    public void planterMais_Test() { // Séréna
        Cultivation parcelle = new Cultivation(new Location(1, 1), 1, 2);

        // Simule la saisie de 1 puis Entrée pour sélectionner le maïs.
        Scanner scanner = new Scanner("1\n");
        parcelle.plant(scanner);
        scanner.close();

        // Vérifie que le type de culture enregistré est bien le maïs.
        assertEquals(CrType.CORN, parcelle.getType());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie le statut de la culture : pas plantée, plantée, en cours, puis prête.
     *
     * @author Théo
     * @throws InterruptedException si l'attente est interrompue
     */
    @Test
    public void getStatus_Test() throws InterruptedException { // Théo
        assertEquals("not planted", cultivation.getStatus());
        Scanner scanner = new Scanner("3\n");
        cultivation.plant(scanner);
        scanner.close();
        assertEquals("WHEAT planted, production not started", cultivation.getStatus());
        cultivation.startProduction(CrType.WHEAT);
        assertEquals("WHEAT production in progress", cultivation.getStatus());
        Thread.sleep(cultivation.getTproduction() * 1000 + 500);
        assertEquals("WHEAT READY! You can harvest", cultivation.getStatus());
    }

}
