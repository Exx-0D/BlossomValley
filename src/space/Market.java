package src.space;

import java.util.ArrayList;

import src.space.prodsite.ProdSite;

import src.farm.Location;


public class Market extends Space {
    private ArrayList<ProdSite> freeProdSites = new ArrayList<>();

    public Market(Location position){
        super(position);
    }

    

}
