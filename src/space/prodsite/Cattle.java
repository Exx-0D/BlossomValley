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

public class Cattle extends ProdSite { // création classe avec attributs - Emilie

    // ==================== Attributs ====================

    private final CaType type;
    private boolean feedStatus = false;

    // ==================== Constructeur ====================

    public Cattle(Location p_position, int p_tproduction, int p_qproduction, CaType p_animal) { //constructeur (Ambre)
        super(p_position, p_tproduction, p_qproduction); //appel position de location, appel tprod, qprod et collectstatus de prodsite (Ambre)
        this.type = p_animal;
    }

    // ==================== Méthodes ====================

    @Override
    public CaType getType() { //get type animal (Ambre)
        return this.type;
    }

    // ------------------------------------------------------------

    @Override
    public String getSymbol() { // Théo
        return "A";
    }

    // ------------------------------------------------------------

    @Override
    public void startProduction(PType p_type) { //(ambre)
        if (feedStatus == false) {
            feedStatus = true;

            Timer timer = new Timer(); //création object timer
            TimerTask task = new TimerTask() { // task a faire a la fin du timer
                @Override
                public void run() { // quoi exécuté une fois timer terminé
                    System.out.println("L'animal à produit ! Ses resourses sont prête à être récolté");
                    collectStatus = true;
                    timer.cancel();
                }
            };
            timer.schedule(task, getTproduction() * 1000); // donne un temps au timer (seconde convertion en milisecondes)
        }
    }

    // ------------------------------------------------------------

    @Override
    public void resetStatus() { // (Emilie)
        this.feedStatus = false;
    }

    // ------------------------------------------------------------

    @Override
    public void menuProdsite(Farm farm, Scanner scanner) { // Ambre
        String choix = "";

        while (!choix.equals("0")) {
            Main.clearScreen();
            System.out.println("Elevage : " + this.type); // this.type = milk / wool
            System.out.println("1. Nourrir l'animal");
            System.out.println("2. Récolter");
            System.out.println("0. Retour");
            System.out.print("Votre choix : ");

            //enlève espaces autour (trim)
            choix = scanner.nextLine().trim();
            Main.skipLines();

            switch (choix) {
                // nourrir
                case "1":
                    if (this.feedStatus) {
                        System.out.println("L'animal a déjà été nourri.");
                        break;
                    }

                    this.startProduction(this.type);
                    System.out.println("L'animal est nourri.");
                    break;

                // récolte
                case "2":
                    if (!this.collectStatus) {
                        System.out.println("Rien à récolter pour le moment.");
                        break;
                    }

                    this.collect(farm.getStock());
                    System.out.println("Récolté : " + getQproduction() + " " + this.type);
                    break;

                case "0":
                    System.out.println("Vous quittez l'élevage");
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
