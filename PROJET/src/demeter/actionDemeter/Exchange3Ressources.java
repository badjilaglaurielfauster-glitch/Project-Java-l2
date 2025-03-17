package demeter.actionDemeter;
import util.*;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

public class Exchange3Ressources implements Action{
    private GameManager gManager;



    public Exchange3Ressources(GameManager gManager){
        this.gManager = gManager;
    }

    /**
     * Makes the current player exchange ressources
     * 
     */
    public void act()throws CantMakeThisActionException{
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

        
        if(value > 0 && value <5){
            ressource.put(ressourcesOfGame.get(value), 3);
        }
        else{
            throw new CantMakeThisActionException("le nombre choisi ne correspond pas a une ressoure");
        }

        System.out.println("contre quelle ressource voulez vous l'echanger ecrivez 1:pour minerais , 2 pour blé , 3 pour mouton , 4 pour bois");
        int value2 = scanner.nextInt()-1;

        if(value2 > 0 && value2 <5){
            if (this.gManager.getCurrentPlayer().hasEnoughMoney(ressource)){
                this.gManager.getCurrentPlayer().removeResource(ressourcesOfGame.get(value2),3);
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