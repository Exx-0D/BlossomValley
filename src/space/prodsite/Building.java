package src.space.prodsite;

import src.product.type.BuType;
import src.product.type.CaType;
import src.product.type.CrType;
import src.product.type.PType;
import src.space.prodsite.ProdSite;
import src.product.Stock;

import java.util.Scanner;
import java.util.TimerTask;

import src.farm.Location;

public class Building extends ProdSite { // Emilie
    private final BuType type; 
    private boolean startStatus = false; //false = pas de prod
    private Stock stock;
    
    public Building(Location p_position, int p_tproduction, int p_qproduction, BuType p_function) { // Constructeur de la classe Building - Emilie
        super(p_position, p_tproduction, p_qproduction); // Appelle le constructeur de la classe mère ProdSite
        this.type = p_function;
    }

    @Override 
    public BuType getType(){ // retourne la fonction du bâtiment - Emilie
        return this.type;
    }

    @Override
    public void resetStatus(){ //reset du status (Ambre)
        this.startStatus=false;
    }

    @Override 
    public void startProduction(PType buType){ // Fait par Séréna
        if (resetStatus == true){
            Timer timer = new Timer(); //création object timer
            TimerTask task = new TimerTask(){ // task a faire a la fin du timer
                @Override
                public void run(){ // quoi exécuté une fois timer terminé
                    System.out.println("Le batiment a terminé sa production ! La production est prete");
                    this.collectStatus = true;
                }
            };
            timer.schedule(task, getTproduction(buType)*1000); // donne un temps au timer (seconde convertion en milisecondes)

        } 


    //Menu intéraction fait par séréna et émilie
    public void menuBuilding() {
    Scanner scanner = new Scanner(System.in);
    int choice = 0;

    while (choice != 2) {
        // Affiche le menu Building
        System.out.println(" --- Building --- ");
        System.out.println("1. Lancer la production");
        System.out.println("2. Quitter");
        System.out.print("Votre choix : ");
        choice = scanner.nextInt();

        switch (choice) {
            case 1:
                if (this.startStatus) {
                    this.startProduction(this.type);
                    System.out.println("Production lancée : " + this.type);
                } else {
                    System.out.println("Production déjà en cours.");
                }
                break;
            case 2:
                System.out.println("Retour au menu précédent.");
                break;
            default:
                System.out.println("Choix invalide, réessayez.");
        }
    }

    public boolean ReadyProd(PType ingredient) { // Faite par Séréna 
        return stock.getQuantity(ingredient) >= 1; 
    }


    @Override
    public void startProduction(PType buType, Scanner scanner) { // Faite par Séréna 
        System.out.println("Quelle production voulez-vous lancer ?");
        System.out.println("1. Farine");
        System.out.println("2. Fromage");
        System.out.println("3. Tissu");
        System.out.print("Votre choix : ");

        String choix = scanner.nextLine().trim();
        PType ingredient;
        String produit;

        switch (choix) {
            case "1":
                ingredient = CrType.WHEAT;
                produit = "Farine";
                break;
            case "2":
                ingredient = CaType.MILK;
                produit = "Fromage";
                break;
            case "3":
                ingredient = CaType.WOOL;
                produit = "Tissu";
                break;
            default:
                System.out.println("Choix invalide.");
                return;
        }

        if (!ReadyProd(ingredient)) {
            System.out.println("Ingrédient manquant : " + ingredient);
            return;
        }

        long dureeMillis = getTproduction(buType) * 1000L;
        stock.subStock(ingredient, 1);

        Timer timer = new Timer();
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                Building.this.collectStatus = true;
                System.out.println(produit + " : la production est prête !");
                timer.cancel();
            }
        };

        timer.schedule(task, dureeMillis);
    }
    
  
}