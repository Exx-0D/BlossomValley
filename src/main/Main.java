package src.main;

import java.util.Scanner;

import src.farm.Farm;
import src.space.prodsite.Cattle;
import src.farm.Farmer;
import src.farm.Location;
import src.product.Stock;
import src.product.type.CaType;

class Main {

    // ==================== Menu principal ====================

    public static boolean mainMenu(Farm farm, Scanner scanner) { //menu générale - Théo et Ambre
        // Affichage du menu principal
        System.out.println("1. Display the farm's overview"); //stat farm, argent, fermier, ferme
        System.out.println("2. Display available products in stock"); // affiche stock
        for (int i = 0; i < farm.getStructureList().size(); i++) {
            System.out.println((i + 3) + ". Go to the following location: " + farm.getStructureList().get(i));
        }
        System.out.println("0. Quit the game ");

        System.out.print("Your choice: ");

        // Gestion de l'entrée utilisateur
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number !!");
            scanner.next(); // Consomme l'entrée invalide
        }
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 0) {
            System.out.print("Goodbye!");
            return false;
        } else if (choice < 0 || choice > farm.getStructureList().size() + 2) {
            System.out.println("Invalid choice. Please try again !! ");
        } else if (choice <= 2) {
            switch (choice) {
                case 1:
                    farm.printSummary();
                    break;
                case 2:
                    farm.getStock().visuStock();
                    break;
            }
        } else {
            farm.getStructureList().get(choice - 3).menuProdsite(farm, scanner); // Interaction avec la structure choisie
        }

        return true;
    }

    // ==================== Intro ====================

    public static void intro(Scanner scanner) { // Théo
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
        System.out.println("La NASA sonne l'alerte : un astéroïde semble se diriger vers la Terre.");
        scanner.nextLine();
        System.out.println("L'impact est estimé dans 30 jours.");
        scanner.nextLine();
        System.out.println("La seule solution semble être la station HYPERION-03.");
        scanner.nextLine();
        System.out.println("Tickets are on sale now...");
        scanner.nextLine();
        System.out.println("===========================");
        System.out.println("Tu es un simple fermier au sein de Blossom Valley.");
        scanner.nextLine();
        System.out.println("Travaille dur, développe ta ferme et économise assez d'argent pour acheter ton ticket et gagner le droit de vivre.");
        scanner.nextLine();
        System.out.println();
        System.out.println();
    }

    // ==================== Main ====================

    public static void main(String[] args) { // Théo
        Scanner scanner = new Scanner(System.in);
        intro(scanner);
        System.out.println("Welcome to your farm ! ");

        Farm farm = new Farm(10, new Farmer("John", 200), new Stock());
        farm.addSpace(new Cattle(new Location(0, 0), 100, 100, CaType.MILK));

        // Boucle principale du jeu
        boolean inGame = true;
        while (inGame) {
            inGame = mainMenu(farm, scanner);
        }
        scanner.close();
    }
    //prints modifiés par Malak

}
