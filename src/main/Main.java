package src.main;

import java.util.Scanner;
import java.util.Timer;
import java.util.TimerTask;

import src.farm.Farm;
import src.farm.Farmer;
import src.farm.Location;
import src.product.Stock;
import src.space.Market;
import src.space.prodsite.ProdSite;
import src.product.type.PType;

public class Main {

    // ==================== Attributs ====================

    private static int tutoStep = 0;
    private static int tutoBalance = 0;
    private static int day = 1;
    private static int ticketPrice = 10000;
    private static Timer timer = new Timer();
    private static Farm openFarm = null;
    private static ProdSite openSite = null;
    private static boolean endStarted = false;
    private static boolean openRadio = false;
    private static String radioMessage = "";

    // ==================== Menu principal ====================

    public static boolean mainMenu(Farm farm, Scanner scanner) { //menu générale - Théo et Ambre //modif Malak
        printMainMenu(farm);
        openFarm = farm;

        // Gestion de l'entrée utilisateur
        String line = scanner.nextLine().trim();
        openFarm = null;
        skipLines();

        if (day > 30) {
            return true;
        }

        int choice = -1;
        for (int i = 0; i < farm.getStructureList().size() + 6; i++) {
            if (line.equals("" + i)) {
                choice = i;
            }
        }

        if (choice == 0) {
            System.out.print("Goodbye!");
            return false;
        } else if (choice < 0 || choice > farm.getStructureList().size() + 5) {
            System.out.println("Invalid choice. Please try again.");
        } else if (choice <= 5) {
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
                    clearScreen();
                    return true;
                case 4:
                    if (buyTicket(farm, scanner)) {
                        return false;
                    }
                    break;
                case 5:
                    help();
                    break;
            }
        } else {
            farm.getFarmer().move(farm.getStructureList().get(choice - 6).getPosition()); // Déplacement du fermier sur la structure choisie
            farm.getStructureList().get(choice - 6).menuProdsite(farm, scanner); // Interaction avec la structure choisie
            clearScreen();
            return true;
        }

        pause(scanner);
        clearScreen();
        return true;
    }

    // ==================== Affichage ====================

    public static void printMainMenu(Farm farm) { // Théo
        System.out.println("Day " + day + "/30 - Balance: " + farm.getFarmer().getBalance() + " coins");
        System.out.println();
        tutorial(farm);
        // Affichage du menu principal
        farm.printGrid();
        System.out.println();
        System.out.println("1. Display the farm's overview"); //stat farm, argent, fermier, ferme
        System.out.println("2. Display available products in stock"); // affiche stock
        if (!radioMessage.equals("")) {
            System.out.println("3. Listen to the radio - Bip bip bip!");
        } else {
            System.out.println("3. Listen to the radio");
        }
        System.out.println("4. Buy your ticket");
        System.out.println();
        System.out.println("Go to:");
        for (int i = 0; i < farm.getStructureList().size(); i++) {
            String line = (i + 6) + ". " + farm.getStructureList().get(i);
            if (farm.getStructureList().get(i).isReady()) {
                line = ">>> " + line + " READY! <<<";
            } else {
                line = "    " + line;
            }
            System.out.println(line);
        }
        System.out.println();
        System.out.println("5. Help");
        System.out.println("0. Quit the game ");

        System.out.print("Your choice: ");
    }

    // ------------------------------------------------------------

    public static void refresh(String message) { // Théo
        if (openFarm == null && openSite == null && !openRadio) {
            return;
        }
        if (day > 30) {
            startEnd();
            return;
        }
        clearScreen();
        System.out.println("*** " + message + " ***");
        System.out.println();
        if (openRadio) {
            printRadio();
        } else if (openSite != null) {
            openSite.printMenu();
        } else {
            printMainMenu(openFarm);
        }
    }

    // ------------------------------------------------------------

    public static String readChoice(ProdSite site, Scanner scanner) { // Théo
        openSite = site;
        String choice = "0";
        if (day <= 30) {
            choice = scanner.nextLine().trim();
        }
        openSite = null;
        if (day > 30) {
            return "0";
        }
        return choice;
    }

    // ------------------------------------------------------------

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
        System.out.print("Press Enter to continue...");
        scanner.nextLine();
    }

    // ==================== Intro ====================

    public static void intro(Scanner scanner) { // Théo
        clearScreen();
        System.out.println("Alert from NASA !!! An asteroid appears to be heading towards Earth.");
        scanner.nextLine();
        System.out.println("The impact is expected in 30 days");
        scanner.nextLine();
        System.out.println("The only solution seems to be the HYPERION-03 space station");
        scanner.nextLine();
        System.out.println("Tickets are on sale now...");
        scanner.nextLine();
        System.out.println("===========================");
        System.out.println("You are just an ordinary farmer in Blossom Valley");
        scanner.nextLine();
        System.out.println("Work hard, develop your farm and save enough money to buy your ticket and earn the right to survive !");
        scanner.nextLine();
        System.out.println();
        System.out.println();//modif des prints par Malak
    }

    // ==================== Tutoriel ====================
    //prints modifiés par Malak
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
                System.out.println("TUTO 1/4 : Go to the market and buy your first production site (100 coins)");
                System.out.println("Tip: start with a Cultivation site or a Cattle farm. Buildings (Mill, Cheese factory, Weaving factory) need an ingredient (wheat, milk or wool) that you don't have yet.");
                System.out.println();
                break;
            case 2:
                System.out.println("TUTO 2/4 : Go to your production site, start the production, wait a little, then harvest.");
                System.out.println();
                break;
            case 3:
                System.out.println("TUTO 3/4 : Go back to the market to sell your products.");
                System.out.println();
                break;
            case 4:
                System.out.println("TUTO 4/4 : Well done! You have 30 days to earn enough money to buy your ticket to HYPERION-03.");
                System.out.println("Remember to listen to the radio too... You never know :) ");
                System.out.println();
                startTime();
                tutoStep = 0;
                break;
        }
    }

    // ==================== Aide ====================

    public static void help() { // Théo
        System.out.println("--- Help ---");
        System.out.println("Goal: earn " + ticketPrice + " coins and buy your ticket before the end of day 30.");
        System.out.println();
        System.out.println("1. Go to the market and buy a production site.");
        System.out.println("2. Go to your production site, start the production, wait a little, then harvest.");
        System.out.println("3. Go back to the market to sell your products.");
        System.out.println("4. When you have enough money, choose \"Buy your ticket\" in the main menu.");
        System.out.println();
        System.out.println("Buildings (Mill, Cheese factory, Weaving factory) need an ingredient (wheat, milk or wool).");
        System.out.println("Option 1 shows your money and your farm, option 2 shows your products.");
    }

    // ==================== Radio ====================
    //prints modifiés par Malak

    public static boolean radio(Scanner scanner) { // Théo
        openRadio = true;
        printRadio();
        String message = scanner.nextLine().trim();
        openRadio = false;
        radioMessage = "";
        if (day > 30) {
            return false;
        }
        if (message.equals("SOS")) {
            clearScreen();
            System.out.println("... A signal responds. A light appears in the sky.");
            scanner.nextLine();
            System.out.println("A spaceship gently lands in the middle of your field.");
            scanner.nextLine();
            System.out.println("A strange voice comes from the radio: \"We heard you, human. You are the only one who took the time to listen.\"");
            scanner.nextLine();
            System.out.println();
            System.out.println("The aliens explain everything: Earth was never in danger. It is the HYPERION-03 station that is doomed.");
            scanner.nextLine();
            System.out.println("Those who bought their tickets will never return. Those who had doubts have disappeared.");
            scanner.nextLine();
            System.out.println("You, however, are saved.");
            scanner.nextLine();
            System.out.println();
            if (day == 1) {
                System.out.println("For 1 day, you produced, sold, and counted every single coin.");
            } else {
                System.out.println("For " + day + " days, you produced, sold, and counted every single coin.");
            }
            scanner.nextLine();
            System.out.println("But it wasn't your money that saved you. It was your willingness to listen.");
            scanner.nextLine();
            System.out.println("Production is not the purpose of life.");
            scanner.nextLine();
            System.out.println("Look around you, listen to others, and take the time to hear what they have to say");
            scanner.nextLine();
            System.out.println();
            System.out.println("THE END.");
            scanner.nextLine();
            return true;
        }
        if (!message.equals("")) {
            System.out.println("Message sent... No response.");
            pause(scanner);
        }
        return false;
    }

    // ------------------------------------------------------------

    public static void printRadio() { // Théo
        if (radioMessage.equals("")) {
            System.out.println("You turn on the radio... No unusual signal.");
        } else {
            System.out.println("You turn on the radio... Bip bip bip!");
            System.out.println();
            System.out.println(radioMessage);
            System.out.println();
        }
        System.out.print("Send a message? (leave blank to turn it off): ");
    }

    // ------------------------------------------------------------

    public static String getRadioMessage() { // Théo
        switch (day) {
            case 2:
                return "NASA: \"The asteroid is still on its way. HYPERION-03 is your only chance. Buy your ticket now!\"";
            case 4:
            case 24:
                return "A strange voice: \"8-5-12-12-15  8-21-13-1-14\"";
            case 7:
                return "A neighbour: \"I watched the sky all night... I did not see any asteroid. Is anyone listening?\"";
            case 9:
            case 29:
                return "A strange voice: \"?su raeh uoy naC\"";
            case 12:
                return "The government: \"Your neighbour has moved away. Do not listen to rumours. Keep working.\"";
            case 14:
            case 22:
                return "A strange voice: \". .- .-. - ....  .. ...  ... .- ..-. . .-.-.- .-.-.- .-.-.-  - .... .  ... - .- - .. --- -.  .. ...  -. --- - .-.-.- .-.-.- .-.-.-  -.. ---  -. --- -  --. --- .-.-.- .-.-.- .-.-.- \"";
            case 17:
                return "HYPERION-03: \"The alarms ring every night up here... They told us not to talk about it.\"";
            case 19:
            case 27:
                return "A strange voice: \"Sfxly... Hp lcp nwzdp. Tq jzf yppo spwa, nlww fd. Escpp wpeepcd lcp pyzfrs.\"";
            default:
                return "";
        }
    }

    // ==================== Billet ====================
    //prints modifiés par Malak

    public static boolean buyTicket(Farm farm, Scanner scanner) { // Théo
        if (!farm.getFarmer().verifBalance(ticketPrice)) {
            System.out.println("The ticket costs " + ticketPrice + " coins. You are " + (ticketPrice - farm.getFarmer().getBalance()) + " coins short.");
            return false;
        }
        farm.getFarmer().subBalance(ticketPrice);
        clearScreen();
        System.out.println("You board the shuttle, clutching your ticket in your hand.");
        scanner.nextLine();
        System.out.println("Destination: HYPERION-03. The other passengers are smiling: they made it too :) ");
        scanner.nextLine();
        System.out.println("Through the window, Earth grows smaller... intact. No asteroid in sight.");
        scanner.nextLine();
        System.out.println();
        System.out.println("Suddenly, an alarm goes off. The station begins to shake.");
        scanner.nextLine();
        System.out.println("The signals you never listened to were telling the truth: it wasn't Earth that was in danger.");
        scanner.nextLine();
        System.out.println("In a silent flash, HYPERION-03 explodes.");
        scanner.nextLine();
        System.out.println("...");
        scanner.nextLine();
        System.out.println("...");
        scanner.nextLine();
        System.out.println("...");
        scanner.nextLine();
        System.out.println();
        if (day == 1) {
            System.out.println("For 1 day, you produced, sold, and counted every single coin.");
        } else {
            System.out.println("For " + day + " days, you produced, sold, and counted every single coin.");
        }
        scanner.nextLine();
        System.out.println("You gave everything for that ticket, never once looking up from your field.");
        scanner.nextLine();
        System.out.println("Production is not the purpose of life.");
        scanner.nextLine();
        System.out.println("If you had taken the time to listen to others, you would still be here.");
        scanner.nextLine();
        System.out.println();
        System.out.println("THE END.");
        scanner.nextLine();
        return true;
    }

    // ==================== Fin du jour 30 ====================

    public static void startEnd() { // Théo
        endStarted = true;
        clearScreen();
        System.out.println("Day 30 dawns. The sky is calm, with no asteroid in sight.");
    }

    // ==================== Temps ====================

    public static void startTime() { // Théo
        TimerTask task = new TimerTask() {
            @Override
            public void run() {
                day++;
                String message = getRadioMessage();
                if (message.equals("")) {
                    refresh("A new day begins");
                } else {
                    radioMessage = message;
                    refresh("A new day begins. Bip bip bip! New message on the radio");
                }
            }
        };
        timer.schedule(task, 240000, 240000);
    }

    // ==================== Main ====================
    //prints modif par Malak
    public static void main(String[] args) { // Théo
        Scanner scanner = new Scanner(System.in);
        intro(scanner);
        String name;
        do {
            System.out.print("What is your name? : ");
            name = scanner.nextLine().trim();
        } while (name.equals(""));
        System.out.print("Would you like to follow the tutorial? (y/n): ");
        if (scanner.nextLine().trim().equals("y")) {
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
                if (!endStarted) {
                    startEnd();
                    scanner.nextLine();
                }
                clearScreen();
                System.out.println("Someone knocks at your door. Two men in dark suits are standing outside.");
                scanner.nextLine();
                System.out.println("\"You did not buy your ticket. The government has concluded that you did not believe the announcement.\"");
                scanner.nextLine();
                System.out.println("You think back to the neighbours who disappeared, and the strange messages on the radio...");
                scanner.nextLine();
                System.out.println("The door closes behind you. You are reported missing.");
                scanner.nextLine();
                System.out.println();
                System.out.println("For 30 days, you produced, sold, and counted every single coin.");
                scanner.nextLine();
                System.out.println("But you never took the time to listen to what was happening around you...");
                scanner.nextLine();
                System.out.println("Production is not the purpose of life.");
                scanner.nextLine();
                System.out.println("Look around you, listen to others: they may have had something to tell you.");
                scanner.nextLine();
                System.out.println();
                System.out.println("THE END.");
                scanner.nextLine();
                inGame = false;
            } else {
                inGame = mainMenu(farm, scanner);
            }
        }
        timer.cancel();
        scanner.close();
        System.exit(0);
    }

}
