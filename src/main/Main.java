package src.main;

import java.util.Scanner;

import src.farm.Farm;
import src.space.prodsite.Cattle;
import src.farm.Farmer;
import src.farm.Location;
import src.product.Stock;
import src.product.type.CaType;

class Main {

    
    public static boolean mainMenu(Farm farm, Scanner scanner){ //menu générale - Théo et Ambre
        // Affichage du menu principal
        System.out.println("1. Afficher le résumé de la ferme"); //stat farm, argent, fermier, ferme
        System.out.println("2. Afficher les produits disponibles dans le stock"); // affiche stock
        for (int i = 0; i < farm.getStructureList().size(); i++) {
            System.out.println((i + 3) + ". Se rendre à l'emplacement suivant: " + farm.getStructureList().get(i));
        }
        System.out.println("0. Quitter le jeu");

        System.out.println("Votre choix : "); 

        // Gestion de l'entrée utilisateur
        while (!scanner.hasNextInt()) {
            System.out.println("Veuillez entrer un nombre valide.");
            scanner.next(); // Consomme l'entrée invalide
        }
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if (choice == 0) {
            System.out.print("Au revoir !"); 
            return false;
        } else if (choice < 0 || choice > farm.getStructureList().size() + 2) {
            System.out.println("Choix invalide. Veuillez réessayer.");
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

    public static void main(String[] args) { // Théo
        System.out.println("Bienvenue dans votre ferme !");

        Farm farm = new Farm(10, new Farmer("John", 200), new Stock());
        farm.addSpace(new Cattle(new Location(0, 0), 100, 100, CaType.MILK));

        // Boucle principale du jeu
        Scanner scanner = new Scanner(System.in);
        boolean inGame = true;
        while (inGame) {
            inGame = mainMenu(farm, scanner);
        }
        scanner.close();
    }

}