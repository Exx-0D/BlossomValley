package src.main;

import java.util.Scanner;

import src.farm.Farm;
import src.space.Structure;

class Main {

    
    public void mainMenu(Farm farm){ //menu générale
        // Affichage du menu principal
        System.out.println("Bienvenue dans votre ferme ! Que voulez-vous faire ?");
        System.out.println("1. Afficher le résumé de la ferme"); //stat farm, argent, fermier, ferme
        System.out.println("2. Afficher les produits disponibles dans le stock"); // affiche stock
        for (int i = 0; i < farm.getStructureList().size(); i++) {
            System.out.println((i + 3) + ". Se rendre à l'emplacement suivant: " + farm.getStructureList().get(i));
        }
        System.out.println("0. Quitter le jeu");

        System.out.print("Votre choix : "); 

        // Gestion de l'entrée utilisateur
        Scanner scanner = new Scanner(System.in);
        int choice = scanner.nextInt();
        scanner.close();
        
        if (choice == 0) {
            System.out.print("Au revoir !"); 

            return;
        } else if (choice <= 2) {
            switch (choice) {
                case 1:
                    farm.printSummary();
                case 2:
                    farm.getStock().visuStock();
            }
        } else if (choice >= farm.getStructureList().size() + 2) {
            System.out.println("Choix invalide. Veuillez réessayer.");
        } else {
            farm.getStructureList().get(choice - 3).menuProdsite(); // Interaction avec la structure choisie
        }

        
        
    }

}