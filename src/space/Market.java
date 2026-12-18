package src.space;

import java.util.ArrayList;
import java.util.Scanner;

import src.space.prodsite.ProdSite;
import src.farm.Farm;
import src.farm.Location;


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

    

}
