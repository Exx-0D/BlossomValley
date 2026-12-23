package src.space.prodsite;

import src.product.type.CaType;
import src.product.type.PType;
import src.space.prodsite.ProdSite;

import java.util.Timer;
import java.util.TimerTask;
import java.util.Scanner;
import src.product.type.PType;

import src.farm.Location;
import src.farm.Farm;
import src.main.Main;

/**
 * Représente un emplacement d'élevage sur la ferme.
 *
 * @author Emilie
 * @author Ambre
 * @author Théo
 */
public class Cattle extends ProdSite { // création classe avec attributs - Emilie

    // ==================== Attributs ====================

    private final CaType type;
    private boolean feedStatus = false;

    // ==================== Constructeur ====================

    /**
     * Crée un élevage avec sa position sur la ferme, son temps de production, sa quantité de production et son type d'animal / produit.
     *
     * @author Ambre
     * @param p_position la position sur la ferme
     * @param p_tproduction le temps pour produire, en secondes
     * @param p_qproduction la quantité produite
     * @param p_animal le type du produit
     */
    public Cattle(Location p_position, int p_tproduction, int p_qproduction, CaType p_animal) { //constructeur (Ambre)
        super(p_position, p_tproduction, p_qproduction); //appelle le constructeur de ProdSite avec la position, tprod et qprod (Ambre)
        this.type = p_animal;
        this.price = 300;
    }

    // ==================== Méthodes ====================

    /**
     * Renvoie le type de l'animal.
     *
     * @author Ambre
     * @return le type de production
     */
    @Override
    public CaType getType() { //get type animal (Ambre)
        return this.type;
    }

    // ------------------------------------------------------------

    /**
     * Donne la lettre de l'élevage sur la grille.
     *
     * @author Théo
     * @return "A"
     */
    @Override
    public String getSymbol() { // Théo
        return "A";
    }

    // ------------------------------------------------------------

    /**
     * Donne l'état de la production de l'élevage.
     *
     * @author Théo
     * @return le texte affiché dans le menu
     */
    public String getStatus() { // Théo
        if (this.collectStatus) {
            return "READY! You can harvest";
        }
        if (this.feedStatus) {
            return "production in progress";
        }
        return "not fed";
    }

    // ------------------------------------------------------------

    /**
     * Nourrit l'animal et lance le timer de la production. À la fin, la ressource est récoltable.
     *
     * @author Ambre
     * @param p_type le type de produit
     */
    @Override
    public void startProduction(PType p_type) { //(ambre)
        if (feedStatus == false) {
            feedStatus = true;

            Timer timer = new Timer(); //création de l'objet timer
            TimerTask task = new TimerTask() { // tâche à faire à la fin du timer
                @Override
                public void run() { // ce qui est exécuté une fois le timer terminé
                    collectStatus = true;
                    Main.refresh("The animal " + getPosition() + " has finished producing! Its resources are ready to be harvested.");
                    timer.cancel();
                }
            };
            timer.schedule(task, getTproduction() * 1000); // donne un temps au timer (secondes converties en millisecondes)
        }
    }

    // ------------------------------------------------------------

    /**
     * Remet le statut de nourrissage à false pour pouvoir relancer un cycle de production. Appelée par la récolte.
     *
     * @author Emilie
     */
    @Override
    public void resetStatus() { // (Emilie)
        this.feedStatus = false;
    }

    // ------------------------------------------------------------

    /**
     * Affiche le menu de l'élevage avec l'état de sa production.
     *
     * @author Théo
     */
    @Override
    public void printMenu() { // Théo
        System.out.println("--- Cattle: " + this.type + " ---"); // this.type = milk / eggs / wool
        System.out.println("Status: " + this.getStatus());
        System.out.println();
        System.out.println("1. Feed the animal");
        System.out.println("2. Harvest");//Récolter
        System.out.println("0. Exit");
        System.out.print("Your choice: ");
    }

    // ------------------------------------------------------------

    /**
     * Menu de l'élevage : 1 nourrir l'animal, 2 récolter et ajouter au stock si la production est prête, 0 sortir.
     *
     * @author Ambre
     * @param farm la ferme du joueur
     * @param scanner le scanner pour le menu à choix
     */
    @Override
    public void menuProdsite(Farm farm, Scanner scanner) { // Ambre
        String choix = "";

        while (!choix.equals("0")) {
            Main.clearScreen();
            this.printMenu();

            //lit le choix du joueur, sans les espaces autour
            choix = Main.readChoice(this, scanner);
            Main.skipLines();

            switch (choix) {
                // nourrir
                case "1":
                    if (this.feedStatus) {
                        System.out.println("The animal has already been fed !");
                        break;
                    }

                    this.startProduction(this.type);
                    System.out.println("The animal is fed");
                    break;

                // récolte
                case "2":
                    if (!this.collectStatus) {
                        System.out.println("Nothing to harvest at the moment");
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
            if (!choix.equals("0")) {
                Main.pause(scanner);
            }
        }
    }//traduction des prints par Malak

}
