package src.product;

import java.util.HashMap;
import java.util.Map;

import src.product.type.PType;
import src.product.type.BuType;
import src.product.type.CaType;
import src.product.type.CrType;

public class Stock {

    private final static Map<PType, Product> dico = new HashMap<>();

    public Stock() {
        for (PType type : BuType.values()) { // Pour chaque BuType
            dico.put(type, new Product(0, 0, type)); // Ajoute un élément <type, Product> dans le dictionnaire
        }
        for (PType type : CaType.values()) { // Pour chaque CaType
            dico.put(type, new Product(0, 0, type)); // Ajoute un élément <type, Product> dans le dictionnaire
        }
        for (PType type : CrType.values()) { // Pour chaque CrType
            dico.put(type, new Product(0, 0, type)); // Ajoute un élément <type, Product> dans le dictionnaire
        }
    }

    public void addStock(PType type, int quantity) {
        Product product = dico.get(type); // Récupère le Product associé à la clé type dans le dictionnaire
        if (product != null) { // Vérifie si le Product existe
            product.addQuantity(quantity); // Ajoute quantity à l'attribut quantity de product
        }
    }

    public void subStock(PType type, int quantity) {
        Product product = dico.get(type); // Récupère le Product associé à la clé type dans le dictionnaire
        if (product != null) { // Vérifie si le Product existe
            product.subQuantity(quantity); // Soustrait quantity de l'attribut quantity de product
        }
    }

    public void visuStock() {
        for (Map.Entry<PType, Product> entry : dico.entrySet()) { // Pour chaque pair clé-valeur du dictionnaire
            PType type = entry.getKey();  // 
            Product product = entry.getValue();
            System.out.println("Type: " + type + ", Quantity: " + product.getQuantity() + ", Price: " + product.getPrice());
        }
    }
    
}
