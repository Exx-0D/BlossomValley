package src.space.prodsite;

import src.product.type.CaType;
import src.product.type.PType;
import src.space.prodsite.ProdSite;

import java.util.Timer;
import java.util.TimerTask;
import src.product.type.PType;

import src.farm.Location;

public class Cattle extends ProdSite { // création classe avec attributs - Emilie
    private final CaType type;
    private boolean feedStatus = false;

    public Cattle(Location p_position, int p_tproduction, int p_qproduction, CaType p_animal) { //constructeur (Ambre) 
        super(p_position, p_tproduction, p_qproduction); //appel position de location, appel tprod, qprod et collectstatus de prodsite (Ambre)
        this.type = p_animal;
    }

    @Override 
    public CaType getType() { //get type animal (Ambre)
        return this.type;
    }

    @Override 
    public void startProduction(PType p_type){ //(ambre)
        if (feedStatus == false){
            feedStatus = true;
            Timer timer = new Timer(); //création object timer
            TimerTask task = new TimerTask(){ // task a faire a la fin du timer
                @Override
                public void run(){ // quoi exécuté une fois timer terminé
                    System.out.println("L'animal à produit ! Ses resourses sont prête à être récolté");
                    collectStatus = true;
                    timer.cancel();
                }
            };
            timer.schedule(task, getTproduction()*1000); // donne un temps au timer (seconde convertion en milisecondes)

        } 
  
    }

    @Override
    public void resetStatus(){ // (Emilie)
        this.feedStatus = false;
    }

    @Override
    public void menuProdsite() { // Théo

    }

}