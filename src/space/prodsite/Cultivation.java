package src.space.prodsite;

import src.product.type.CrType;
import src.space.prodsite.ProdSite;
import src.farm.Location;

import java.util.Timer;
import java.util.TimerTask;

public class Cultivation extends ProdSite { // fonction du Cultivation - Emilie
    private CrType type; // crops = culture
    private boolean plantStatus = false; // indique s'il y a une culture ou pas
    private boolean waterStatus = false;// start = culture arosée ou pas

    public Cultivation(Location p_position, int p_tproduction, int p_qproduction, boolean p_collectStatus) { // Constructeur de la classe Cultivation - Emilie
        super(p_position, p_tproduction, p_qproduction); // Appelle le constructeur de la classe mère ProdSite
    }

    @Override
    public CrType getType() { // retourne le produit cultivé - Emilie
        return this.type;
    }

    @Override // fait par Malak - override car je redéfinis une méthode de la classe mère 
    public void resetStatus() {
        this.plantStatus = false;
        this.waterStatus = false;
    }

    @Override
    public void startProduction(PType p_type) { // fait par Iterai
        if (plantStatus && waterStatus) { // vérifie que les plantes sois planté et arosé
            Timer timer = new Timer(); // crée le timer en milisecond
            timer.schedule(new TimerTask() { //instacie la tach a faire a la fin du timer
                @Override                                               //
                public void run() {                                     //
                    System.out.println("Vos récoltes sont prêtes !!");  //
                    setCollectStatus(true);                             //
                    timer.cancel();                                     //
                }
            }, getTproduction() * 1000L);
        }
    }


}