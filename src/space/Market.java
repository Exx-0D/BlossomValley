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


public class Market extends Structure {
    private ArrayList<ProdSite> freeProdSites = new ArrayList<>(); //Iterai

    public Market(Location p_position){ //constructeur (Ambre)
        super(p_position); //appel position de location
    }

    public void catalogueProdSite() {
        System.out.println("=================================================================");
        System.out.println("Les batiments de production disponible sont :");
        System.out.println("1. Moulin");
        System.out.println("2. Fromagerie");
        System.out.println("3. Métier à tisser");
        System.out.println("4. culture");
        System.out.println("5. Elevage de vaches");
        System.out.println("6. Elevage de poules");
        System.out.println("7. Elevage de moutons");
    }

    public void sellProduct(ProdSite product) {

    }

    public void menuMarket (Farm farm){
        System.out.println("Le marché : ");
        System.out.println("Votre solde : "+ farm.getFarmer().getBalance());
        System.out.println("1. Acheter un emplacement de production");
        System.out.println("2. Vendre un emplacement");
        System.out.println("0. Retour");

        // Gestion de l'entrée utilisateur
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        scanner.close();

        
        if (choice <=2){
        switch (choice) {
            case 0: System.out.println("Vous quittez le marché");
            return;

            case 1:
                catalogueProdSite(); // voir le vrai nom de la méthode

            case 2:
                sellProduct(farm); // attente de la méthode a faire
            }
        }
        else 
            System.out.println("Choix invalide. Veuillez réessayer.");

        }

    @Override
    public void menuProdsite(Farm farm, Scanner scanner){ //ambre
        System.out.println("Le marché : ");
        System.out.println("Votre solde : "+ farm.getFarmer().getBalance());
        System.out.println("1. Acheter un emplacement de production");
        System.out.println("2. Vendre un emplacement");
        System.out.println("0. Retour");
        System.out.print("Votre choix : ");

        String choix = scanner.nextLine().trim();

        switch (choix) {
            case "1":
                // on cherche la première case libre de la ferme
                Location pos = null;
                for (int x = 0; x < farm.getSize() && pos == null; x++) {
                    for (int y = 0; y < farm.getSize() && pos == null; y++) {
                        if (farm.isFree(x, y)) {
                            pos = new Location(x, y);
                        }
                    }
                }
                if (pos == null) {
                    System.out.println("La ferme est pleine.");
                    return;
                }

                catalogueProdSite();
                System.out.println("0. Annuler");
                System.out.print("Choix du bâtiment : ");

                ProdSite site;

                switch (scanner.nextLine().trim()) {
                    case "1":
                        site = new Building(pos, 30, 1, BuType.FLOUR);
                        break;
                    case "2":
                        site = new Building(pos, 30, 1, BuType.CHEESE);
                        break;
                    case "3":
                        site = new Building(pos, 30, 1, BuType.FABRIC);
                        break;
                    case "4":
                        site = new Cultivation(pos, 30, 1, false);
                        break;
                    case "5":
                        site = new Cattle(pos, 30, 1, CaType.MILK);
                        break;
                    case "6":
                        site = new Cattle(pos, 30, 1, CaType.EGGS);
                        break;
                    case "7":
                        site = new Cattle(pos, 30, 1, CaType.WOOL);
                        break;
                    default: // 0 ou autre
                        System.out.println("Achat annulé.");
                        return;
                }

                if (!farm.getFarmer().verifBalance(site.getPrice())) { // pas assez argent
                    System.out.println("Solde insuffisant : il faut " + site.getPrice());
                    return;
                }

                farm.getFarmer().subBalance(site.getPrice()); // on paye
                farm.addSpace(site); // on ajoute a la ferme
                System.out.println("Achat effectué.");
                break;

            case "2":
                // affiche les structures de la ferme (numérotées a partir de 1)
                for (int i = 0; i < farm.getStructureList().size(); i++) {
                    System.out.println((i + 1) + ". " + farm.getStructureList().get(i).getClass().getSimpleName());
                }
                System.out.print("Numéro à vendre (0 pour annuler) : ");

                int num;
                try {
                    num = Integer.parseInt(scanner.nextLine().trim()); // texte -> nombre
                } catch (NumberFormatException e) {
                    System.out.println("Vente annulée.");
                    return;
                }

                if (num < 1 || num > farm.getStructureList().size()) { // 0 ou numéro qui n'existe pas
                    System.out.println("Vente annulée.");
                    return;
                }

                Structure choisi = farm.getStructureList().get(num - 1); // la liste commence a 0
                if (!(choisi instanceof ProdSite)) { // si pas emplacement prod
                    System.out.println("Cet endroit ne peut pas être vendu.");
                    return;
                }

                ProdSite vendu = (ProdSite) choisi;
                farm.getFarmer().addBalance(vendu.getPrice() / 2); //rembourse la moitié prix
                farm.subSpace(vendu); // retire l'emplacement
                System.out.println("Emplacement vendu pour " + vendu.getPrice() / 2 + ".");
                break;
            case "0":
                System.out.println("Vous quittez le marché");
                break;

            default:
                System.out.println("Choix invalide. Veuillez réessayer.");
        }
    }

    

}
