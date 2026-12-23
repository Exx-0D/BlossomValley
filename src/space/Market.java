package src.space;

import java.util.ArrayList;
import java.util.Scanner;

import src.space.prodsite.ProdSite;
import src.farm.Farm;
import src.farm.Location;
import src.space.prodsite.Building;
import src.space.prodsite.Cattle;
import src.space.prodsite.Cultivation;
import src.product.type.BuType;
import src.product.type.CaType;
import src.product.type.PType;
import src.product.Product;
import src.main.Main;

/**
 * Là où le fermier achète des sites de production et vend son stock.
 *
 * @author Ambre
 * @author Théo
 * @author Iterai
 * @author Malak
 * @author Emilie
 */
public class Market extends Structure {

    // ==================== Attributs ====================

    private ArrayList<ProdSite> freeProdSites = new ArrayList<>(); //Iterai
    private boolean cancelled = false;

    // ==================== Constructeur ====================

    /**
     * Initie le marché à la position donnée.
     *
     * @author Ambre
     * @param p_position la position du marché sur la ferme
     */
    public Market(Location p_position) { //constructeur (Ambre)
        super(p_position); //appelle le constructeur de Structure avec la position
    }

    // ==================== Méthodes ====================

    /**
     * Donne la lettre du marché sur la grille.
     *
     * @author Théo
     * @return "M"
     */
    @Override
    public String getSymbol() { // Théo
        return "M";
    }

    // ------------------------------------------------------------

    /**
     * Permet l'affichage des choix possibles dans le marché.
     *
     * @author Iterai
     */
    public void catalogueProdSite() {
        System.out.println("=================================================================");
        System.out.println("The available production sites for sale are :");
        System.out.println("1. Building : Mill (600 coins)");
        System.out.println("2. Building : Cheese factory (600 coins)");
        System.out.println("3. Building : Weaving factory (600 coins)");
        System.out.println("4. Cultivation site (100 coins)");
        System.out.println("5. Cattle : Cow farming (300 coins)");
        System.out.println("6. Cattle : Chicken farming (300 coins)");
        System.out.println("7. Cattle : Sheep farming (300 coins)");
        System.out.println("0. Cancel");
        System.out.println("=================================================================");
    } //traduction des prints par Malak

    // ------------------------------------------------------------

    /**
     * Permet au joueur d'acheter un des 7 sites de production du catalogue, en choisissant son type et ses coordonnées sur la ferme.
     * Vérifie que la position est dans les limites de la ferme, qu'elle est libre et que le fermier a assez d'argent.
     * Le site est alors ajouté à la ferme et le solde est mis à jour. Le joueur peut annuler avec 0 (type) ou -1 (position X).
     *
     * @author Malak
     * @param farm la ferme dans laquelle le site de production sera installé
     * @param scanner permet de récupérer les choix et les coordonnées saisis par le joueur
     */
    public void buyFreeProdSite(Farm farm, Scanner scanner) { //Fait par Malak
        //La ferme est passée en paramètre pour accéder à la grille et au solde du fermier

        catalogueProdSite(); //Affichage du catalogue

        int choice; //variable qui contiendra le numéro choisi par le joueur

        do { // do parce qu'on veut obligatoirement demander un choix au joueur au moins une fois
            System.out.print("Choose a production site (0-7): ");

            //boucle permettant de vérifier que la saisie du joueur est bien un entier
            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.next(); //récupère et élimine la saisie incorrecte pour permettre une nouvelle tentative
                System.out.print("Your choice: ");
            }

            choice = scanner.nextInt(); //récupère le nombre choisi et le stocke dans la variable choice
            if (choice < 0 || choice > 7) {
                System.out.println("Invalid choice please try again !!");
            }
        } while (choice < 0 || choice > 7);
        //tant que le choix est invalide, je redemande au joueur de saisir un choix
        // si le choix est valide, on sort de la boucle et on continue le programme

        if (choice == 0) {
            scanner.nextLine();
            this.cancelled = true;
            return;
        }

        farm.printGrid();
        System.out.println();

        //Demande des coordonnées du bâtiment choisi
        System.out.print("Enter the X position (column, -1 to cancel) : ");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number.");
            scanner.next();
            System.out.print("Enter the X position (column, -1 to cancel) : ");
        }
        int x = scanner.nextInt();
        if (x == -1) {
            scanner.nextLine();
            this.cancelled = true;
            return;
        }

        System.out.print("Enter the Y position (row) : ");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number.");
            scanner.next();
            System.out.print("Enter the Y position (row) : ");
        }
        int y = scanner.nextInt();
        scanner.nextLine();

        //Je vérifie si les coordonnées choisies se trouvent dans la ferme 1) et ensuite si elles sont libres 2)

        if (x < 0 || x >= farm.getSize() || y < 0 || y >= farm.getSize()) {
            System.out.println("Invalid position!");
            return; //on quitte la méthode si les coordonnées dépassent la grille
        }

        //si la pos est déjà occupée par un autre bâtiment
        if (!farm.isFree(x, y)) {
            System.out.println("This location is already occupied!");
            return;
        }

        //Création du site de prod choisi =>
        ProdSite building = null;

        switch (choice) {
            case 1:
                building = new Building(new Location(x, y), 10, 5, BuType.FLOUR);
                break;

            case 2:
                building = new Building(new Location(x, y), 15, 5, BuType.CHEESE);
                break;

            case 3:
                building = new Building(new Location(x, y), 20, 5, BuType.FABRIC);
                break;

            case 4:
                building = new Cultivation(new Location(x, y), 10, 5);
                break;

            case 5:
                building = new Cattle(new Location(x, y), 10, 5, CaType.MILK);
                break;

            case 6:
                building = new Cattle(new Location(x, y), 10, 5, CaType.EGGS);
                break;

            case 7:
                building = new Cattle(new Location(x, y), 10, 5, CaType.WOOL);
                break;
        }

        int price = building.getPrice(); //on récupère le prix du site choisi et on le stocke dans la var price

        //je vérifie s'il a suffisamment d'argent
        if (!farm.getFarmer().verifBalance(price)) {
            System.out.println("You don't have enough money!");
            return;
        }

        //L'achat est fait
        farm.getFarmer().subBalance(price);
        farm.addSpace(building); //on ajoute le bâtiment à la ferme

        System.out.println("Purchase successful!");
        System.out.println("Your new balance: " + farm.getFarmer().getBalance()); //on affiche son solde dispo après l'achat
    }

    // ------------------------------------------------------------

    /**
     * Vend une quantité d'un produit. Vérifie que la quantité est positive et que le stock est suffisant, retire la quantité du stock,
     * puis ajoute prix unitaire × quantité au solde du fermier. Si la vente est impossible, rien n'est modifié.
     *
     * @author Emilie
     * @param p_farm la ferme (stock et fermier)
     * @param p_product le produit vendu (type et prix unitaire)
     * @param quantity la quantité à vendre
     */
    public void sellProduct(Farm p_farm, Product p_product, int quantity) { // Fait par Emilie
        PType type = p_product.getType();

        // Vérifier qu'il y a la quantité nécessaire
        if (quantity <= 0 || p_farm.getStock().getQuantity(type) < quantity) {
            System.out.println("Not enough stock to sell " + quantity + " " + type);
            return;
        }

        // Retirer la quantité du stock
        p_farm.getStock().subStock(type, quantity);

        // Ajouter la somme au solde du fermier
        p_farm.getFarmer().addBalance(p_product.getPrice() * quantity);

        System.out.println("Sale completed: " + quantity + " " + type);
        System.out.println("Your new balance: " + p_farm.getFarmer().getBalance());
    }//traduction des prints par Malak

    // ------------------------------------------------------------

    /**
     * Menu du marché : 1 acheter un site, 2 vendre un produit, 0 sortir.
     *
     * @author Ambre
     * @param farm la ferme du joueur
     * @param scanner le scanner pour le menu à choix
     */
    @Override
    public void menuProdsite(Farm farm, Scanner scanner) { //ambre
        String choix = "";

        while (!choix.equals("0")) {
            Main.clearScreen();
            System.out.println("--- Market ---");
            System.out.println("Balance: " + farm.getFarmer().getBalance() + " coins");
            System.out.println();
            System.out.println("1. Buy a production site");
            System.out.println("2. Sell a product");
            System.out.println("0. Exit");
            System.out.print("Your choice: ");

            choix = scanner.nextLine().trim();
            this.cancelled = false;
            Main.skipLines();

            switch (choix) {
                case "1":
                    buyFreeProdSite(farm, scanner);
                    break;

                case "2":
                    ArrayList<PType> produits = farm.getStock().getTypes();
                    for (int i = 0; i < produits.size(); i++) {
                        PType type = produits.get(i);
                        System.out.println((i + 1) + ". " + type + " - " + farm.getStock().getProduct(type).getPrice() + " coins (you have " + farm.getStock().getQuantity(type) + ")");
                    }
                    System.out.println("0. Cancel");

                    int num;
                    do {
                        System.out.print("Product to sell (0-" + produits.size() + ") : ");
                        while (!scanner.hasNextInt()) {
                            System.out.println("Please enter a valid number.");
                            scanner.next();
                        }
                        num = scanner.nextInt();
                    } while (num < 0 || num > produits.size());

                    if (num == 0) {
                        scanner.nextLine();
                        this.cancelled = true;
                        break;
                    }

                    System.out.print("Quantity to sell (0 to cancel) : ");
                    while (!scanner.hasNextInt()) {
                        System.out.println("Please enter a valid number.");
                        scanner.next();
                    }
                    int quantite = scanner.nextInt();
                    scanner.nextLine();

                    if (quantite == 0) {
                        this.cancelled = true;
                        break;
                    }

                    sellProduct(farm, farm.getStock().getProduct(produits.get(num - 1)), quantite);
                    break;

                case "0":
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            if (!choix.equals("0") && !this.cancelled) {
                Main.pause(scanner);
            }
        }//traduction des prints par Malak
    }

}
