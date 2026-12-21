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
    private static int day = 30;
    private static int ticketPrice = 10000;
    private static Timer timer = new Timer();

    // ==================== Menu principal ====================

    public static boolean mainMenu(Farm farm, Scanner scanner) { //menu générale - Théo et Ambre
        // Affichage du menu principal
        System.out.println("1. Display the farm's overview"); //stat farm, argent, fermier, ferme
        System.out.println("2. Display available products in stock"); // affiche stock
        System.out.println("3. Écouter la radio");
        for (int i = 0; i < farm.getStructureList().size(); i++) {
            System.out.println((i + 4) + ". Go to the following location: " + farm.getStructureList().get(i));
        }
        System.out.println((farm.getStructureList().size() + 4) + ". Acheter ton billet");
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
        } else if (choice < 0 || choice > farm.getStructureList().size() + 4) {
            System.out.println("Invalid choice. Please try again !! ");
        } else if (choice <= 3) {
            switch (choice) {
                case 1:
                    farm.printSummary();
                    break;
                case 2:
                    farm.getStock().visuStock();
                    break;
                case 3:
                    if (radio(scanner)) {
                        return false;
                    }
                    break;
            }
        } else if (choice == farm.getStructureList().size() + 4) {
            if (buyTicket(farm, scanner)) {
                return false;
            }
        } else {
            farm.getStructureList().get(choice - 4).menuProdsite(farm, scanner); // Interaction avec la structure choisie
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

    // ==================== Radio ====================

    public static boolean radio(Scanner scanner) { // Théo
        System.out.println("Tu allumes la radio... Aucun signal particulier.");
        System.out.print("Envoyer un message ? (vide pour éteindre) : ");
        String message = scanner.nextLine().trim();
        if (message.equals("SOS")) {
            clearScreen();
            System.out.println("... Un signal répond. Une lumière apparaît dans le ciel.");
            scanner.nextLine();
            System.out.println("Un vaisseau se pose doucement au milieu de ton champ.");
            scanner.nextLine();
            System.out.println("Une voix étrange sort de la radio : \"Nous t'avons entendu, humain. Tu es le seul à avoir pris le temps d'écouter.\"");
            scanner.nextLine();
            System.out.println();
            System.out.println("Les aliens t'expliquent tout : la Terre n'a jamais été menacée. C'est la station HYPERION-03 qui court à sa perte.");
            scanner.nextLine();
            System.out.println("Ceux qui ont acheté leur billet n'en reviendront pas. Ceux qui doutaient ont disparu.");
            scanner.nextLine();
            System.out.println("Toi, tu es sauvé.");
            scanner.nextLine();
            System.out.println();
            if (day == 1) {
                System.out.println("Pendant 1 jour, tu as produit, vendu, compté chaque pièce.");
            } else {
                System.out.println("Pendant " + day + " jours, tu as produit, vendu, compté chaque pièce.");
            }
            scanner.nextLine();
            System.out.println("Mais ce n'est pas ton argent qui t'a sauvé, c'est ton écoute.");
            scanner.nextLine();
            System.out.println("La production n'est pas le but de la vie.");
            scanner.nextLine();
            System.out.println("Regarde autour de toi, écoute les autres, et prends le temps de les entendre.");
            scanner.nextLine();
            System.out.println();
            System.out.println("FIN");
            scanner.nextLine();
            return true;
        }
        if (!message.equals("")) {
            System.out.println("Message envoyé... Aucune réponse.");
        }
        return false;
    }

    // ==================== Billet ====================

    public static boolean buyTicket(Farm farm, Scanner scanner) { // Théo
        if (!farm.getFarmer().verifBalance(ticketPrice)) {
            System.out.println("Le billet coûte " + ticketPrice + " pièces. Il te manque " + (ticketPrice - farm.getFarmer().getBalance()) + " pièces.");
            return false;
        }
        farm.getFarmer().subBalance(ticketPrice);
        clearScreen();
        System.out.println("Tu montes dans la navette, ton billet serré dans la main.");
        scanner.nextLine();
        System.out.println("Direction HYPERION-03. Autour de toi, les autres passagers sourient : eux aussi ont réussi.");
        scanner.nextLine();
        System.out.println("Par le hublot, la Terre s'éloigne... intacte. Aucun astéroïde à l'horizon.");
        scanner.nextLine();
        System.out.println();
        System.out.println("Soudain, une alarme retentit. La station se met à trembler.");
        scanner.nextLine();
        System.out.println("Les signaux que tu n'as jamais écoutés disaient vrai : ce n'est pas la Terre qui était menacée.");
        scanner.nextLine();
        System.out.println("Dans un éclair silencieux, HYPERION-03 explose.");
        scanner.nextLine();
        System.out.println();
        if (day == 1) {
            System.out.println("Pendant 1 jour, tu as produit, vendu, compté chaque pièce.");
        } else {
            System.out.println("Pendant " + day + " jours, tu as produit, vendu, compté chaque pièce.");
        }
        scanner.nextLine();
        System.out.println("Tu as tout donné pour ce billet, sans jamais lever les yeux de ton champ.");
        scanner.nextLine();
        System.out.println("La production n'est pas le but de la vie.");
        scanner.nextLine();
        System.out.println("Si tu avais pris le temps d'écouter les autres, tu serais encore là.");
        scanner.nextLine();
        System.out.println();
        System.out.println("FIN");
        scanner.nextLine();
        return true;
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
                clearScreen();
                System.out.println("Le 30e jour se lève. Le ciel est calme, aucun astéroïde à l'horizon.");
                scanner.nextLine();
                System.out.println("On frappe à ta porte. Deux hommes en costume sombre se tiennent devant toi.");
                scanner.nextLine();
                System.out.println("\"Vous n'avez pas acheté votre billet. Le gouvernement en a conclu que vous ne croyiez pas à l'annonce.\"");
                scanner.nextLine();
                System.out.println("Tu repenses aux voisins qui ont disparu, aux messages étranges à la radio...");
                scanner.nextLine();
                System.out.println("La porte se referme derrière toi. Tu es porté disparu.");
                scanner.nextLine();
                System.out.println();
                System.out.println("Pendant 30 jours, tu as produit, vendu, compté chaque pièce.");
                scanner.nextLine();
                System.out.println("Mais tu n'as jamais pris le temps d'écouter ce qui se passait autour de toi.");
                scanner.nextLine();
                System.out.println("La production n'est pas le but de la vie.");
                scanner.nextLine();
                System.out.println("Regarde autour de toi, écoute les autres : ils avaient peut-être quelque chose à te dire.");
                scanner.nextLine();
                System.out.println();
                System.out.println("FIN");
                scanner.nextLine();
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
