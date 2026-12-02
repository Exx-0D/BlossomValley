package src.space.prodsite;

import src.product.type.CrType;
import src.space.prodsite.ProdSite;
import src.farm.Location;

public class Cultivation extends ProdSite { // fonction du Cultivation - Emilie
    private CrType crops; // crops = culture
    private boolean plantStatus = false; // indique s'il y a une culture ou pas
    private boolean waterStatus = false;// start = culture arosée ou pas

    public Cultivation(Location p_position, int p_tproduction, int p_qproduction) { // Constructeur de la classe Cultivation - Emilie
        super(p_position, p_tproduction, p_qproduction); // Appelle le constructeur de la classe mère ProdSite
    }

    public CrType getCrops() { // retourne le produit cultivé - Emilie
        return this.crops;
    }
}