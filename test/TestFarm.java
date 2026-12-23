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

/**
 * Teste la classe Farm.
 *
 * @author Théo
 * @author Séréna
 * @author Malak
 */
public class TestFarm { // Théo

    // ==================== Attributs ====================

    private Farm farm;
    private Cattle cattle;

    // ==================== Initialisation ====================

    /**
     * Crée une ferme vide et un élevage avant chaque test.
     *
     * @author Théo
     */
    @BeforeEach
    void init() {
        farm = new Farm(10, new Farmer("Michel", 1000), new Stock());
        cattle = new Cattle(new Location(2, 3), 10, 5, CaType.MILK);
    }

    // ==================== Tests ====================

    /**
     * Vérifie qu'une nouvelle ferme n'a aucune structure.
     *
     * @author Théo
     */
    @Test
    public void getStructureListEmpty_Test() { // Théo
        assertEquals(0, farm.getStructureList().size());
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la liste contient la structure ajoutée.
     *
     * @author Théo
     */
    @Test
    public void getStructureList_Test() { // Théo
        farm.addSpace(cattle);
        assertEquals(cattle, farm.getStructureList().get(0));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'une case est libre dans une ferme vide.
     *
     * @author Théo
     */
    @Test
    public void isFreeEmpty_Test() { // Théo
        assertTrue(farm.isFree(2, 3));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie qu'une case occupée n'est pas libre.
     *
     * @author Théo
     */
    @Test
    public void isFreeOccupied_Test() { // Théo
        farm.addSpace(cattle);
        assertFalse(farm.isFree(2, 3));
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la case voisine d'une structure reste libre.
     *
     * @author Théo
     */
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

    /**
     * Vérifie que la méthode addSpace ajoute correctement la structure à l'ArrayList structureList (elle est présente dans la liste).
     *
     * @author Malak
     */
    @Test
    public void addSpaceContainsStructure_Test() { // Malak
        farm.addSpace(cattle);
        assertTrue(farm.getStructureList().contains(cattle));
        // pour vérifier que ce qu'on ajoute est bien dedans
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que structureList n'est plus vide après l'ajout d'une structure avec addSpace.
     *
     * @author Malak
     */
    @Test
    public void addSpaceNotEmpty_Test() { // Malak
        farm.addSpace(cattle);
        assertTrue(farm.getStructureList().size() != 0);
        // pour vérifier que lorsqu'on ajoute l'arraylist n'est plus vide puisqu'elle contient désormais quelque chose
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la méthode subSpace supprime correctement une structure de l'ArrayList.
     *
     * @author Malak
     */
    @Test
    public void subSpace_Test() { // Malak
        farm.addSpace(cattle);
        farm.subSpace(cattle);
        assertFalse(farm.getStructureList().contains(cattle)); //ne contient plus cattle car je viens de le retirer
    }

    // ------------------------------------------------------------

    /**
     * Vérifie que la taille de l'ArrayList revient à 0 quand on ajoute puis on retire une structure.
     *
     * @author Malak
     */
    @Test
    public void subSpaceSize_Test() { // Malak
        farm.addSpace(cattle);
        farm.subSpace(cattle);
        assertTrue(farm.getStructureList().size() == 0);
    } //pr vérifier que la taille diminue de 1 quand on retire un élément

}
