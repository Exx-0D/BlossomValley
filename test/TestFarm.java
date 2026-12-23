package test;

import src.farm.Farm;
import src.farm.Farmer;
import src.farm.Location;
import src.product.Stock;
import src.product.type.CaType;
import src.space.prodsite.Cattle;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class TestFarm { // Théo

    // ==================== Attributs ====================

    private Farm farm;
    private Cattle cattle;

    // ==================== Initialisation ====================

    @BeforeEach
    void init() {
        farm = new Farm(10, new Farmer("Michel", 1000), new Stock());
        cattle = new Cattle(new Location(2, 3), 10, 5, CaType.MILK);
    }

    // ==================== Tests ====================

    @Test
    public void getStructureListEmpty_Test() { // Théo
        assertEquals(0, farm.getStructureList().size());
    }

    // ------------------------------------------------------------

    @Test
    public void getStructureList_Test() { // Théo
        farm.addSpace(cattle);
        assertEquals(cattle, farm.getStructureList().get(0));
    }

    // ------------------------------------------------------------

    @Test
    public void isFreeEmpty_Test() { // Théo
        assertTrue(farm.isFree(2, 3));
    }

    // ------------------------------------------------------------

    @Test
    public void isFreeOccupied_Test() { // Théo
        farm.addSpace(cattle);
        assertFalse(farm.isFree(2, 3));
    }

    // ------------------------------------------------------------

    @Test
    public void isFreeNeighbour_Test() { // Théo
        farm.addSpace(cattle);
        assertTrue(farm.isFree(2, 4));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que les trois getters restituent les valeurs du constructeur.
     *
     * @author Séréna
     */
    @Test
    public void constructeurFarm_Test() { // Séréna
        Farmer fermier = new Farmer("Séréna", 100);
        Stock stock = new Stock();

        Farm farm = new Farm(8, fermier, stock);

        // Vérifie les trois valeurs données au constructeur.
        assertEquals(8, farm.getSize());
        assertEquals(fermier, farm.getFarmer());
        assertEquals(stock, farm.getStock());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que getStock renvoie le nouveau stock après son remplacement.
     *
     * @author Séréna
     */
    @Test
    public void setStockFarm_Test() { // Séréna
        Farm farm = new Farm(8, new Farmer("Séréna", 100), new Stock());
        Stock nouveauStock = new Stock();

        farm.setStock(nouveauStock);

        // Le getter doit renvoyer le stock de remplacement.
        assertEquals(nouveauStock, farm.getStock());
    }

    // ------------------------------------------------------------

    @Test
    public void addSpaceContainsStructure_Test() { // Malak
        farm.addSpace(cattle);
        assertTrue(farm.getStructureList().contains(cattle));
        // pour vérifier que ce qu'on ajoute est bien dedans
    }

    // ------------------------------------------------------------

    @Test
    public void addSpaceNotEmpty_Test() { // Malak
        farm.addSpace(cattle);
        assertTrue(farm.getStructureList().size() != 0);
        // pour vérifier que lorsqu'on ajoute l'arraylist est non null puisqu'il désormais contient quelque chose
    }

    // ------------------------------------------------------------

    @Test
    public void subSpace_Test() { // Malak
        farm.addSpace(cattle);
        farm.subSpace(cattle);
        assertFalse(farm.getStructureList().contains(cattle)); //ne le contient plus cattle car je viens de le retirer
    }

    // ------------------------------------------------------------

    @Test
    public void subSpaceSize_Test() { // Malak
        farm.addSpace(cattle);
        farm.subSpace(cattle);
        assertTrue(farm.getStructureList().size() == 0);
    } //pr vérifier que la taille diminue de 1 quand on retire un élément

}
