package demeter.actionDemeter;
import util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;



import util.Building;
import util.CantMakeThisActionException;
import util.GameManager;
import util.Port;
import util.Ressources;

public class ExchangeRessourcesViaPort implements Action{

    private GameManager gManager;
    public ExchangeRessourcesViaPort(GameManager gManager) {
        this.gManager = gManager;
    }
    /*
     * make the player exchange ressources if he has port else throw CantMakeThisActionException
     * if the player tries to exchange more than he has throw CantMakeThisActionException
     * 
     */
    public void act() throws CantMakeThisActionException{
        boolean hasPort = false;
        for (Building b : this.gManager.getCurrentPlayer().getBuildings()){
            if(b instanceof Port) {
                hasPort = true;
                break;
            }
        }
        if (!hasPort){
            throw new CantMakeThisActionException("you don't have a Port");
        }

        System.out.println("quelle ressource voulez vous obtenir? ecrivez 1:pour minerais , 2 pour blé , 3 pour mouton , 4 pour bois");
        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);
        int value = scanner.nextInt() -1;
        HashMap<Ressources,Integer> ressource = new HashMap<>();
        ArrayList<Ressources> ressourcesOfGame = new ArrayList<>();
        ressourcesOfGame.add(Ressources.ORE);
        ressourcesOfGame.add(Ressources.WHEAT);
        ressourcesOfGame.add(Ressources.SHEEP);
        ressourcesOfGame.add(Ressources.WOOD);
        if(value >= 0 && value <4){
            ressource.put(ressourcesOfGame.get(value), 2);
        }
        else{
            throw new CantMakeThisActionException("le nombre choisi ne correspond pas a une ressoure");
        }
        System.out.println("contre quelle ressource voulez vous l'echanger ecrivez 1:pour minerais , 2 pour blé , 3 pour mouton , 4 pour bois");
        int value2 = scanner.nextInt()-1;

        if(value2 > 0 && value2 <4){
            if (this.gManager.getCurrentPlayer().hasEnoughMoney(ressource)){
                this.gManager.getCurrentPlayer().removeResource(ressourcesOfGame.get(value2),2);
                this.gManager.getCurrentPlayer().addRessource(ressourcesOfGame.get(value),1);
            }
            else{
                throw new CantMakeThisActionException("pas assez de ressources necessaires");
            }

        }
        else {
            throw new CantMakeThisActionException("le nombre choisi ne correspond pas a une ressource");
        }



        
    } 


    /**
     *  provide the name of the action 
     * 
     * */
    public String getActionName(){
        return "Echange 3 ressources identiques contre 3 autres";
    }
    
}
