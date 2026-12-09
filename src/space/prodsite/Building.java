package src.space.prodsite;

import src.product.type.BuType;
import src.product.type.PType;
import src.space.prodsite.ProdSite;
import src.farm.Location;

public class Building extends ProdSite { // Emilie
    private final BuType type; 
    private boolean startStatus = false; //false = pas de prod
    
    public Building(Location p_position, int p_tproduction, int p_qproduction, BuType p_function) { // Constructeur de la classe Building - Emilie
        super(p_position, p_tproduction, p_qproduction); // Appelle le constructeur de la classe mère ProdSite
        this.type = p_function;
    }

    @Override 
    public BuType getType(){ // retourne la fonction du bâtiment - Emilie
        return this.type;
    }

    @Override
    public void resetStatus(){ //reset du status (Ambre)
        this.startStatus=false;
    }

    @Override 
    public void startProduction(PType buType){ // Fait par Séréna
        if (Boolean resetStatus== true){
            Timer timer = new Timer(); //création object timer
            TimerTask task = new TimerTask(){ // task a faire a la fin du timer
                @Override
                public void run(){ // quoi exécuté une fois timer terminé
                    System.out.println("Le batiment a terminé sa production ! La production est prete");
                    this.collectStatus = true;
                }
            };
            timer.schedule(task, getTproduction(buType)*1000); // donne un temps au timer (seconde convertion en milisecondes)

        } 


    //Menu intéraction fait par séréna et émilie

    
    
  
}