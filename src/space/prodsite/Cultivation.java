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

public class Cultivation extends ProdSite { // fonction du Cultivation - Emilie

    // ==================== Attributs ====================

    private CrType type; // crops = culture
    private boolean plantStatus = false; // indique s'il y a une culture ou pas
    private boolean waterStatus = false; // start = culture arosée ou pas

    // ==================== Constructeur ====================

    public Cultivation(Location p_position, int p_tproduction, int p_qproduction, boolean p_collectStatus) { // Constructeur de la classe Cultivation - Emilie
        super(p_position, p_tproduction, p_qproduction); // Appelle le constructeur de la classe mère ProdSite
    }

    // ==================== Méthodes ====================

    @Override
    public CrType getType() { // retourne le produit cultivé - Emilie
        return this.type;
    }

    // ------------------------------------------------------------

    @Override
    public String getSymbol() { // Théo
        return "C";
    }

    // ------------------------------------------------------------

    @Override
    public String toString() { // Théo
        if (!this.plantStatus) {
            return this.getClass().getSimpleName() + " : not planted " + this.getPosition();
        }
        return super.toString();
    }

    // ------------------------------------------------------------

    @Override // fait par Malak - override car je redéfinis une méthode de la classe mère
    public void resetStatus() {
        this.plantStatus = false;
        this.waterStatus = false;
    }

    // ------------------------------------------------------------

    @Override
    public void startProduction(PType p_type) { // fait par Iterai
        if (this.plantStatus && !this.waterStatus) { // vérifie que les plantes sois planté et arosé
            this.waterStatus = true;
            Timer timer = new Timer(); // crée le timer en milisecond
            timer.schedule(new TimerTask() { //instacie la tach a faire a la fin du timer
                @Override                                               //
                public void run() {                                     //
                    System.out.println("Vos récoltes sont prêtes !!");  //
                    collectStatus = true;                               //
                    timer.cancel();                                     //
                }
            }, getTproduction() * 1000L);
        }
    }

    // ------------------------------------------------------------

    public void plant(Scanner scanner) { // Serena
        System.out.println("Que voulez-vous planter ?");
        System.out.println("1. Maïs");
        System.out.println("2. Carottes");
        System.out.println("3. Blé");
        System.out.print("Votre choix : ");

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
            default:
                System.out.println("Choix invalide.");
                return;
        }

        this.plantStatus = true;
    }

    // ------------------------------------------------------------

    @Override
    public void menuProdsite(Farm farm, Scanner scanner) {
        String choix = "";

        while (!choix.equals("0")) {
            Main.clearScreen();
            System.out.println("--- Cultivation ---");
            System.out.println("1. Planter");
            System.out.println("2. Lancer la production");
            System.out.println("3. Récolter");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            choix = scanner.nextLine().trim();
            Main.skipLines();

            switch (choix) {
                case "1":
                    if (this.plantStatus) {
                        System.out.println("Une culture est déjà plantée.");
                        break;
                    }

                    this.plant(scanner);
                    break;

                case "2":
                    if (!this.plantStatus) {
                        System.out.println("Plantez d'abord une culture.");
                        break;
                    }

                    if (this.waterStatus) {
                        System.out.println("La culture a déjà été arrosée.");
                        break;
                    }

                    this.startProduction(this.type);
                    System.out.println("La culture est arrosée.");
                    break;

                case "3":
                    if (!this.collectStatus) {
                        System.out.println("Rien à récolter pour le moment.");
                        break;
                    }

                    this.collect(farm.getStock());
                    System.out.println("Récolté : " + getQproduction() + " " + this.type);
                    break;

                case "0":
                    System.out.println("Vous quittez la culture");
                    break;

                default:
                    System.out.println("Choix invalide.");
            }
            if (!choix.equals("0")) {
                Main.pause(scanner);
            }
        }
    }

}
