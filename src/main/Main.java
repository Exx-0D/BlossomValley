package src.main;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

import src.farm.Farm;
import src.farm.Farmer;
import src.farm.Location;
import src.product.Stock;
import src.space.Market;
import src.product.type.PType;

public class Main {

    // ==================== Attributs ====================

    private static int tutoStep = 0;
    private static int tutoBalance = 0;
    private static int day = 1;
    private static Timer timer = new Timer();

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
        skipLines();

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

        pause(scanner);
        clearScreen();
        return true;
    }

    // ==================== Affichage ====================

    public static void clearScreen() { // Théo
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    // ------------------------------------------------------------

    public static void skipLines() { // Théo
        System.out.println();
        System.out.println();
        System.out.println();
    }

    // ------------------------------------------------------------

    public static void pause(Scanner scanner) { // Théo
        System.out.println();
        System.out.print("Appuie sur Entrée pour continuer...");
        scanner.nextLine();
    }

    // ==================== Intro ====================

    public static void intro(Scanner scanner) { // Théo
        clearScreen();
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

    // ==================== Tutoriel ====================

    public static void tutorial(Farm farm) { // Théo
        if (tutoStep == 0) {
            return;
        }
        if (tutoStep == 1 && farm.getStructureList().size() > 1) {
            tutoStep = 2;
        }
        if (tutoStep == 2) {
            for (PType type : farm.getStock().getTypes()) {
                if (farm.getStock().getQuantity(type) > 0) {
                    tutoStep = 3;
                    tutoBalance = farm.getFarmer().getBalance();
                }
            }
        }
        if (tutoStep == 3 && farm.getFarmer().getBalance() > tutoBalance) {
            tutoStep = 4;
        }

        switch (tutoStep) {
            case 1:
                System.out.println("TUTO 1/4 : Va au marché et achète ton premier site de production (100 pièces).");
                System.out.println("Conseil : évite de commencer par un bâtiment de transformation, il lui faut un ingrédient que tu n'as pas encore.");
                System.out.println();
                break;
            case 2:
                System.out.println("TUTO 2/4 : Va sur ton site, lance la production, attends un peu, puis récolte.");
                System.out.println();
                break;
            case 3:
                System.out.println("TUTO 3/4 : Retourne au marché pour vendre tes produits.");
                System.out.println();
                break;
            case 4:
                System.out.println("TUTO 4/4 : Bravo ! Tu as 30 jours pour réunir assez d'argent et acheter ton ticket pour HYPERION-03.");
                System.out.println("Pense aussi à écouter la radio... on ne sait jamais.");
                System.out.println();
                startTime();
                tutoStep = 0;
                break;
        }
    }

    // ==================== Temps ====================

    public static void startTime() { // Théo
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                day++;
            }
        };
        timer.schedule(task, 240000, 240000);
    }

    // ==================== Main ====================

    public static void main(String[] args) { // Théo
        Scanner scanner = new Scanner(System.in);
        intro(scanner);
        String name;
        do {
            System.out.print("Quel est ton nom ? : ");
            name = scanner.nextLine().trim();
        } while (name.equals(""));
        System.out.print("Veux-tu suivre le tuto ? (o/n) : ");
        if (scanner.nextLine().trim().equals("o")) {
            tutoStep = 1;
        }
        skipLines();
        System.out.println("Welcome to your farm ! ");
        skipLines();

        Farm farm = new Farm(10, new Farmer(name, 200), new Stock());
        farm.addSpace(new Market(new Location(9, 9)));

        // Boucle principale du jeu
        boolean inGame = true;
        if (tutoStep == 0) {
            startTime();
        }
        while (inGame) {
            if (day > 30) {
                System.out.println("Le temps est écoulé... Le gouvernement te considère comme sceptique.");
                System.out.println("Tu es porté disparu. GAME OVER");
                inGame = false;
            } else {
                System.out.println("Jour " + day + "/30");
                tutorial(farm);
                inGame = mainMenu(farm, scanner);
            }
        }
        timer.cancel();
        scanner.close();
    }
    //prints modifiés par Malak

}
