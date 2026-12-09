package src.space.prodsite;

import src.product.type.CrType;
import src.product.type.PType;
import src.space.prodsite.ProdSite;
import src.farm.Location;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

public class Cultivation extends ProdSite { // fonction du Cultivation - Emilie
    private CrType type; // crops = culture
    private boolean plantStatus = false; // indique s'il y a une culture ou pas
    private boolean waterStatus = false;// start = culture arosée ou pas

    public Cultivation(Location p_position, int p_tproduction, int p_qproduction, boolean p_collectStatus) { // Constructeur de la classe Cultivation - Emilie
        super(p_position, p_tproduction, p_qproduction); // Appelle le constructeur de la classe mère ProdSite
    }

    @Override
    public CrType getType() { // retourne le produit cultivé - Emilie
        return this.type;
    }

    @Override // fait par Malak - override car je redéfinis une méthode de la classe mère 
    public void resetStatus() {
        this.plantStatus = false;
        this.waterStatus = false;
    }

    @Override
    public void startProduction(PType p_type) { // fait par Iterai
        if (this.plantStatus && !this.waterStatus) { // vérifie que les plantes sois planté et arosé
            this.waterStatus = true;
            Timer timer = new Timer(); // crée le timer en milisecond
            timer.schedule(new TimerTask() { //instacie la tach a faire a la fin du timer
                @Override                                               //
                public void run() {                                     //
                    System.out.println("Vos récoltes sont prêtes !!");  //
                    collectStatus = true;                       //
                    timer.cancel();                                  //
                }
            }, getTproduction() * 1000L);
        }
    }

    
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

    //Menu intéraction fait par séréna et émilie

    public void MenuCultivation() {
    while (true) {
        System.out.println("\n--- Cultivation ---");
        System.out.println("1. Planter");
        System.out.println("2. Lancer la production");
        System.out.print("Votre choix : ");

        switch (scanner.nextLine().trim()) {
            case "1":
                if (this.plantStatus) {
                    System.out.println("C'est déja planté !");
                    break;
                }

                PType[] types = PType.values();
                for (int i = 0; i < types.length; i++) {
                    System.out.println((i + 1) + ". " + types[i]);
                }

                System.out.print("Quel type voulez-vous planter ? ");
                String saisie = scanner.nextLine().trim();

                try {
                    int numero = Integer.parseInt(saisie);
                    if (numero >= 1 && numero <= types.length) {
                        this.plant(types[numero - 1]);
                    } else {
                        System.out.println("Choisissez un numéro de la liste.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Entrez un numéro.");
                }
                break;

            case "2":
                System.out.println("Plantée : " + (this.plantStatus ? "oui" : "non"));
                System.out.println("Arrosée : " + (this.waterStatus ? "oui" : "non"));
                break;


            default:
                System.out.println("Choix invalide.");
        }
    }
} 
  



}