package src.space;

import java.util.ArrayList;
import src.space.prodsite.ProdSite;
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

    

}
