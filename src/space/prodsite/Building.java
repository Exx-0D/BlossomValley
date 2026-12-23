package src.space.prodsite;

import src.product.type.BuType;
import src.product.type.CaType;
import src.product.type.CrType;
import src.product.type.PType;
import src.space.prodsite.ProdSite;
import src.product.Stock;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

import src.farm.Location;
import src.farm.Farm;
import src.main.Main;

/**
 * Représente un bâtiment de production (moulin, fromagerie, métier à tisser) qui transforme un ingrédient en produit.
 *
 * @author Emilie
 * @author Théo
 * @author Ambre
 * @author Séréna
 */
public class Building extends ProdSite { // Emilie

    // ==================== Attributs ====================

    private final BuType type;
    private boolean startStatus = false; //false = pas de prod

    // ==================== Constructeur ====================

    /**
     * Initialise le bâtiment avec sa position, son temps de production, sa quantité produite et sa fonction.
     *
     * @author Emilie
     * @param p_position la position
     * @param p_tproduction le temps de production en secondes
     * @param p_qproduction la quantité produite
     * @param p_function la fonction
     */
    public Building(Location p_position, int p_tproduction, int p_qproduction, BuType p_function) { // Constructeur de la classe Building - Emilie
        super(p_position, p_tproduction, p_qproduction); // Appelle le constructeur de la classe mère ProdSite
        this.type = p_function;
        this.price = 600;
    }

    // ==================== Méthodes ====================

    /**
     * Renvoie la fonction du bâtiment.
     *
     * @author Emilie
     * @return FLOUR, CHEESE ou FABRIC
     */
    @Override
    public BuType getType() { // retourne la fonction du bâtiment - Emilie
        return this.type;
    }

    // ------------------------------------------------------------

    /**
     * Donne la lettre du bâtiment sur la grille.
     *
     * @author Théo
     * @return "B"
     */
    @Override
    public String getSymbol() { // Théo
        return "B";
    }

    // ------------------------------------------------------------

    /**
     * Donne l'état de la production du bâtiment.
     *
     * @author Théo
     * @return le texte affiché dans le menu
     */
    public String getStatus() { // Théo
        if (this.collectStatus) {
            return "READY! You can harvest";
        }
        if (this.startStatus) {
            return "production in progress";
        }
        return "not started, needs 1 " + this.getIngredient();
    }

    // ------------------------------------------------------------

    /**
     * Remet le statut de lancement à faux pour permettre une nouvelle production après la récolte.
     *
     * @author Ambre
     */
    @Override
    public void resetStatus() { //reset du status (Ambre)
        this.startStatus = false;
    }

    // ------------------------------------------------------------

    /**
     * Donne l'ingrédient nécessaire à la production, selon le type du bâtiment.
     *
     * @author Théo
     * @return le type de l'ingrédient
     */
    public PType getIngredient() { // Théo
        switch (this.type) {
            case FLOUR:
                return CrType.WHEAT;
            case CHEESE:
                return CaType.MILK;
            default:
                return CaType.WOOL;
        }
    }

    // ------------------------------------------------------------

    /**
     * Lance le minuteur de production et ignore une relance avant la réinitialisation du cycle.
     *
     * @author Séréna
     * @param buType le type de produit transmis à l'appel
     */
    @Override
    public void startProduction(PType buType) { // Fait par Séréna
        if (this.startStatus) {
            return;
        }

        this.startStatus = true;

        Timer timer = new Timer(); //création de l'objet timer
        TimerTask task = new TimerTask() { // tâche à faire à la fin du timer
            @Override
            public void run() { // ce qui est exécuté une fois le timer terminé
                collectStatus = true;
                Main.refresh("The building " + getPosition() + " has finished production! The products are ready.");
                timer.cancel();
            }
        };
        timer.schedule(task, getTproduction() * 1000); // donne un temps au timer (secondes converties en millisecondes)
    }

    // ------------------------------------------------------------

    /**
     * Affiche le menu du bâtiment avec l'état de sa production.
     *
     * @author Théo
     */
    @Override
    public void printMenu() { // Théo
        // Affiche le menu Building
        System.out.println("--- Building: " + this.type + " ---");
        System.out.println("Status: " + this.getStatus());
        System.out.println();
        System.out.println("1. Start the production");
        System.out.println("2. Harvest");//Récolter
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    // ------------------------------------------------------------

    //Menu interaction fait par Séréna et Emilie
    /**
     * Permet de lancer une production avec l'ingrédient requis, de récolter ou de quitter.
     *
     * @author Séréna
     * @author Emilie
     * @param farm la ferme, pour l'accès au stock
     * @param scanner la saisie
     */
    @Override
    public void menuProdsite(Farm farm, Scanner scanner) {
        String choice = "";

        while (!choice.equals("0")) {
            Main.clearScreen();
            this.printMenu();
            choice = Main.readChoice(this, scanner);
            Main.skipLines();

            switch (choice) {
                case "1":
                    if (!this.startStatus) {
                        if (!readyProd(getIngredient(), farm.getStock())) {
                            System.out.println("Missing ingredient : " + getIngredient());
                            break;
                        }
                        farm.getStock().subStock(getIngredient(), 1);
                        this.startProduction(this.type);
                        System.out.println("Production started: " + this.type);
                    } else {
                        System.out.println("Production is already in progress.");
                    }
                    break;
                case "2":
                    if (!this.collectStatus) {
                        System.out.println("Nothing to harvest at the moment :( ");
                        break;
                    }
                    this.collect(farm.getStock());
                    System.out.println("Harvested " + getQproduction() + " " + this.type);
                    break;
                case "0":
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
            if (!choice.equals("0")) {
                Main.pause(scanner);
            }
        }
    }//traduction des prints par Malak

    // ------------------------------------------------------------

    /**
     * Vérifie la présence d'au moins une unité de l'ingrédient.
     *
     * @author Séréna
     * @param ingredient l'ingrédient
     * @param stock le stock à consulter
     * @return true si la quantité est d'au moins 1, false sinon
     */
    public boolean readyProd(PType ingredient, Stock stock) { // Faite par Séréna
        return stock.getQuantity(ingredient) >= 1;
    }

}
