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
        System.out.println("The available production sites for sale are :");
        System.out.println("1. Building : Mill");
        System.out.println("2. Building : Cheese factory");
        System.out.println("3. Building : Weaving factory");
        System.out.println("4. Cultivation site");
        System.out.println("5. Cattle : Cow farming");
        System.out.println("6. Cattle : Chicken farming");
        System.out.println("7. Cattle : Sheep farming ");
        System.out.println("=================================================================");
    }//modifié par Malak

    public void BuyFreeProdSite(Farm farm, Scanner scanner){//Fait par Malak
        //À revoir pr Farm en paramètre/ on peut la mettre en attribut de la classe comme on a qu'une seule ferme non ?

        catalogueProdSite(); //Affichage du catalogue

        int choice; //variable qui contiendra le numéro choisi par le joueur

        do {// do parce qu'qu'on veut obligatoirement demander un choix au joueur au moins une fois
            System.out.print("Choose a production site (1-7): ");

            //boucle permettant de vérifier que la saisie du joueur est bien un entier
            while (!scanner.hasNextInt()) {
                System.out.println("Please enter a number.");
                scanner.next();//récupère et élimine la saisie incoreccte pr permettre une nouvelle tentaive
                System.out.print("Your choice: ");
            }

            choice =scanner.nextInt();//récupère le nombre choisi et le stocker dans la variable choice
            if (choice<1 || choice > 7) {
                System.out.println("Invalid choice please try again !!");
            }
        } while (choice < 1 || choice > 7);
        //tant que le choix est invalide, je redemande au joueur de saisir un choix
        // si le choix est valide, on sort de la boucle et on continue le programme

        //Demande des coordonnées du batîment choisi
        System.out.print("Enter the X position :");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number.");
            scanner.next();
            System.out.print("Enter the X position :");
        }
        int x = scanner.nextInt();
        System.out.print("Enter the Y position : ");
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a number.");
            scanner.next();
            System.out.print("Enter the Y position : ");
        }
        int y = scanner.nextInt();
        scanner.nextLine();

        //Je vérifie si les coordonnées choisies se trouvent dans la ferme 1) et ensuite si elles sont libres 2)

        if (x<0 || x>= farm.getSize() || y<0 || y>= farm.getSize()){
            System.out.println("Invalid position!");
            return; //on quitte la méthode si les coorodnnées de2passe la grille
        }

        //si la pos est déjà occupe2e par un autre batiment
        if (!farm.isFree(x, y)){
            System.out.println("This location is already occupied!");
            return;
        }

        //Création du site de prod choisi =>
        ProdSite building = null;

        switch (choice) {
            case 1 :
                building = new Building (new Location(x,y), 10, 5, BuType.FLOUR);
                break;

            case 2 :
                building = new Building(new Location(x, y), 15, 3, BuType.CHEESE);
                break;

            case 3 :
                building = new Building(new Location(x, y), 20, 2, BuType.FABRIC);
                break;

            case 4 :
                building = new Cultivation (new Location(x,y), 10, 5, false );
                break;

            case 5 :
                building = new Cattle (new Location(x,y), 10, 5, CaType.MILK);
                break;

            case 6 :
                building = new Cattle( new Location(x, y), 10, 5, CaType.EGGS);
                break;

            case 7 :
                building = new Cattle(new Location(x, y), 10, 5, CaType.WOOL);
                break;

        }

        int price = building.getPrice();//on récupère le prix de production et on le stocke dans la var price


        //je vérifie s'il a suffisament d'argent
        if (!farm.getFarmer().verifBalance(price)) {
            System.out.println("You don't have enough money!");
            return;
        }

        //L'achat est fait
        farm.getFarmer().subBalance(price);
        farm.addSpace(building); //on ajoute le batiment à la ferme

        System.out.println("Purchase successful!");
        System.out.println("Your new balance: " + farm.getFarmer().getBalance());//on affiche son solde dispo apre1s l'achat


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
                BuyFreeProdSite(farm, scanner);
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
