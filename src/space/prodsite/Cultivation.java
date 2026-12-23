package src.space.prodsite;

import src.product.type.CrType;
import src.product.type.PType;
import src.space.prodsite.ProdSite;
import src.farm.Location;
import src.farm.Farm;
import src.main.Main;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

/**
 * Représente un site de culture où l'on plante, lance la production puis récolte.
 *
 * @author Emilie
 * @author Théo
 * @author Malak
 * @author Iterai
 * @author Séréna
 */
public class Cultivation extends ProdSite { // classe Cultivation - Emilie

    // ==================== Attributs ====================

    private CrType type; // crops = culture
    private boolean plantStatus = false; // indique s'il y a une culture ou pas
    private boolean waterStatus = false; // indique si la culture est arrosée ou pas
    private boolean cancelled = false;

    // ==================== Constructeur ====================

    /**
     * Initialise le site de culture. Au départ, rien n'est planté ni arrosé et le type vaut null.
     *
     * @author Emilie
     * @param p_position la position
     * @param p_tproduction le temps de production en secondes
     * @param p_qproduction la quantité produite
     */
    public Cultivation(Location p_position, int p_tproduction, int p_qproduction) { // Constructeur de la classe Cultivation - Emilie
        super(p_position, p_tproduction, p_qproduction); // Appelle le constructeur de la classe mère ProdSite
    }

    // ==================== Méthodes ====================

    /**
     * Renvoie la culture plantée.
     *
     * @author Emilie
     * @return CORN, CARROTS ou WHEAT, ou null si rien n'a encore été planté
     */
    @Override
    public CrType getType() { // retourne le produit cultivé - Emilie
        return this.type;
    }

    // ------------------------------------------------------------

    /**
     * Donne la lettre de la culture sur la grille.
     *
     * @author Théo
     * @return "C"
     */
    @Override
    public String getSymbol() { // Théo
        return "C";
    }

    // ------------------------------------------------------------

    /**
     * Donne le nom de la culture et sa position, en précisant si rien n'est planté.
     *
     * @author Théo
     * @return le texte affiché dans le menu
     */
    @Override
    public String toString() { // Théo
        if (!this.plantStatus) {
            return this.getClass().getSimpleName() + " : not planted " + this.getPosition();
        }
        return super.toString();
    }

    // ------------------------------------------------------------

    /**
     * Donne l'état de la culture : non plantée, plantée, en production ou prête.
     *
     * @author Théo
     * @return le texte affiché dans le menu
     */
    public String getStatus() { // Théo
        if (!this.plantStatus) {
            return "not planted";
        }
        if (this.collectStatus) {
            return this.type + " READY! You can harvest";
        }
        if (this.waterStatus) {
            return this.type + " production in progress";
        }
        return this.type + " planted, production not started";
    }

    // ------------------------------------------------------------

    /**
     * Réinitialise l'état de la culture après la récolte : remet l'arrosage (l'attribut waterStatus) et la plantation (l'attribut plantStatus) à false.
     *
     * @author Malak
     */
    @Override // fait par Malak - override car je redéfinis une méthode de la classe mère
    public void resetStatus() {
        this.plantStatus = false;
        this.waterStatus = false;
    }

    // ------------------------------------------------------------

    /**
     * Lance un timer si une culture est plantée. À la fin du timer, le joueur est prévenu et peut récolter son champ.
     *
     * @author Iterai
     * @param p_type le type de produit
     */
    @Override
    public void startProduction(PType p_type) { // fait par Iterai
        if (this.plantStatus && !this.waterStatus) { // vérifie que la culture est plantée et pas encore arrosée
            this.waterStatus = true;
            Timer timer = new Timer(); // crée le timer
            timer.schedule(new TimerTask() { //instancie la tâche à faire à la fin du timer
                @Override                                               //
                public void run() {                                     //
                    collectStatus = true;                               //
                    Main.refresh("Your crops " + getPosition() + " are ready to be harvested !");  //vos récoltes sont prêtes
                    timer.cancel();                                     //
                }
            }, getTproduction() * 1000L);
        }
    }

    // ------------------------------------------------------------

    /**
     * Enregistre la culture choisie : maïs, carottes ou blé. Ne plante rien si le joueur annule ou si le choix est invalide.
     *
     * @author Séréna
     * @param scanner le choix de culture
     */
    public void plant(Scanner scanner) { // Séréna
        System.out.println("What do you want to plant ?");
        System.out.println("1. Corn");
        System.out.println("2. Carrots");
        System.out.println("3. Wheat");
        System.out.println("0. Cancel");
        System.out.print("Your choice: ");

        String choix = scanner.nextLine();

        switch (choix) {
            case "1":
                this.type = CrType.CORN;
                break;
            case "2":
                this.type = CrType.CARROTS;
                break;
            case "3":
                this.type = CrType.WHEAT;
                break;
            case "0":
                this.cancelled = true;
                return;
            default:
                System.out.println("Invalid choice. Please try again.");
                return;
        }

        this.plantStatus = true;
        System.out.println(this.type + " planted");
    }//traduction des prints par Malak

    // ------------------------------------------------------------

    /**
     * Affiche le menu de la culture avec son état.
     *
     * @author Théo
     */
    @Override
    public void printMenu() { // Théo
        System.out.println("--- Cultivation ---");
        System.out.println("Status: " + this.getStatus());
        System.out.println();
        System.out.println("1. Plant");
        System.out.println("2. Start production");
        System.out.println("3. Harvest");
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    // ------------------------------------------------------------

    /**
     * Permet de planter, de lancer la production et de récolter.
     *
     * @author Séréna
     * @author Emilie
     * @param farm la ferme, pour l'accès au stock
     * @param scanner la saisie
     */
    @Override
    public void menuProdsite(Farm farm, Scanner scanner) {
        String choix = "";

        while (!choix.equals("0")) {
            Main.clearScreen();
            this.printMenu();

            choix = Main.readChoice(this, scanner);
            this.cancelled = false;
            Main.skipLines();

            switch (choix) {
                case "1":
                    if (this.plantStatus) { //crop => culture
                        System.out.println("A crop has already been planted.");
                        break;
                    }

                    this.plant(scanner);
                    break;

                case "2":
                    if (!this.plantStatus) {
                        System.out.println("You must plant a crop first.");
                        break;
                    }

                    if (this.waterStatus) {
                        System.out.println("Production is already in progress.");
                        break;
                    }

                    this.startProduction(this.type);
                    System.out.println("Production started: " + this.type);
                    break;

                case "3":
                    if (!this.collectStatus) {
                        System.out.println("Nothing to harvest at the moment.");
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
            if (!choix.equals("0") && !this.cancelled) {
                Main.pause(scanner);
            }
        }
    }//traduction des prints par Malak

}
