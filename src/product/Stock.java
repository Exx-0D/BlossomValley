package src.product;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import src.product.type.PType;
import src.product.type.BuType;
import src.product.type.CaType;
import src.product.type.CrType;

/**
 * Représente le stock de la ferme : un produit, avec sa quantité et son prix, pour chaque type.
 *
 * @author Théo
 * @author Séréna
 */
public class Stock {

    // ==================== Attributs ====================

    private final static Map<PType, Product> dico = new HashMap<>();

    // ==================== Constructeur ====================

    /**
     * Crée un stock avec tous les types de produits, en quantité 0.
     *
     * @author Théo
     */
    public Stock() { // Constructeur de la classe Stock - Réalisé par: Théo
        for (PType type : BuType.values()) { // Pour chaque BuType
            dico.put(type, new Product(20, 0, type)); // Ajoute un élément <type, Product> dans le dictionnaire
        }
        for (PType type : CaType.values()) { // Pour chaque CaType
            dico.put(type, new Product(10, 0, type)); // Ajoute un élément <type, Product> dans le dictionnaire
        }
        for (PType type : CrType.values()) { // Pour chaque CrType
            dico.put(type, new Product(5, 0, type)); // Ajoute un élément <type, Product> dans le dictionnaire
        }
    }

    // ==================== Méthodes ====================

    /**
     * Ajoute une quantité d'un produit au stock.
     *
     * @author Théo
     * @param type le type du produit
     * @param quantity la quantité à ajouter
     */
    public void addStock(PType type, int quantity) { // Ajoute quantity à l'attribut quantity du Product associé à la clé type dans le dictionnaire - Réalisé par: Théo
        Product product = dico.get(type); // Récupère le Product associé à la clé type dans le dictionnaire
        if (product != null) { // Vérifie si le Product existe
            product.addQuantity(quantity); // Ajoute quantity à l'attribut quantity de product
        }
    }

    // ------------------------------------------------------------

    /**
     * Retire une quantité d'un produit du stock. Ne fait rien si le stock est insuffisant.
     *
     * @author Théo
     * @param type le type du produit
     * @param quantity la quantité à retirer
     */
    public void subStock(PType type, int quantity) { // Soustrait quantity de l'attribut quantity du Product associé à la clé type dans le dictionnaire - Réalisé par: Théo
        Product product = dico.get(type); // Récupère le Product associé à la clé type dans le dictionnaire
        if (product != null && product.getQuantity() >= quantity) { // Vérifie si le Product existe et si la quantité est suffisante
            product.subQuantity(quantity); // Soustrait quantity de l'attribut quantity de product
        }
    }

    // ------------------------------------------------------------

    /**
     * Affiche le type, la quantité et le prix de chaque produit du stock.
     *
     * @author Théo
     */
    public void visuStock() { // Affiche les informations sur l'ensemble des stocks - Réalisé par: Théo
        for (Map.Entry<PType, Product> entry : dico.entrySet()) { // Pour chaque paire clé-valeur du dictionnaire
            PType type = entry.getKey(); // Récupère la clé (type)
            Product product = entry.getValue(); // Récupère la valeur (product) associée à la clé
            System.out.println("Type: " + type + ", Quantity: " + product.getQuantity() + ", Price: " + product.getPrice()); // Affiche le type, la quantité et le prix
        }
    }

    // ==================== Getters ====================

    /**
     * Consulte la quantité disponible d'un produit.
     *
     * @author Séréna
     * @param type le type de produit
     * @return la quantité disponible, ou 0 si le produit est absent
     */
    public int getQuantity(PType type) { // fait par Séréna
        Product product = dico.get(type);

        if (product == null) {
            return 0;
        }

        return product.getQuantity();
    }

    // ------------------------------------------------------------

    /**
     * Donne la liste des types de produits du stock.
     *
     * @author Théo
     * @return la liste des types
     */
    public ArrayList<PType> getTypes() { // Théo
        return new ArrayList<>(dico.keySet());
    }

    // ------------------------------------------------------------

    /**
     * Donne le produit qui correspond à un type.
     *
     * @author Théo
     * @param type le type du produit
     * @return le produit, ou null si le type n'est pas dans le stock
     */
    public Product getProduct(PType type) { // Théo
        return dico.get(type);
    }

}
