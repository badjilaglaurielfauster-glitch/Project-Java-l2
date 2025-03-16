package demeter.actionDemeter;
import util.*;
import demeter.PlayerDemeter;
import demeter.buildingDemeter.Farm;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;




public class BuildFarm implements Action {

    private GameManager gamemanager;

    public BuildFarm(GameManager gameManager){
        this.gamemanager = gameManager;
    }
    
    @Override
    /**
     * Method to Return the name of the action with his price
     * @return a string with the name and the price of the action
     */
    public String getActionName(){
        return "Construire une ferme (coût : 1 bois / 1 minerai)";
    }

    @Override
    /**
     * method to verify if the action is possible to do and do the action if it's possible
     */
    public void act() throws CantMakeThisActionException {

        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.ORE,1);

        PlayerDemeter p1 =  (PlayerDemeter)this.gamemanager.getCurrentPlayer();

        if(p1.hasEnoughMoney(cost)){
            System.out.println("Selectionnez une position dans le plateau");
            System.out.println("Quel est la coordonnée de X voulu pour votre action ?");
            @SuppressWarnings("resource")
            Scanner scanner1 = new Scanner(System.in);
            int valueX = scanner1.nextInt();

            System.out.println("Quel est la coordonnée de Y voulu pour votre action ?");
            @SuppressWarnings("resource")
            Scanner scanner2 = new Scanner(System.in);
            int valueY = scanner2.nextInt();

            try {
                Farm farm = new Farm(1);
                gamemanager.setBuildingAtPosition(farm, valueX, valueY);
                p1.addBuilding(farm);
                farm.setOwner(p1);
                p1.spendRessources(cost);
            }
            catch(Exception CantMakeThisActionException){
                throw new CantMakeThisActionException("Vous ne pouvez pas placer de ferme à cette position");
            }
        }

        else {
            throw new CantMakeThisActionException("Vous n'avez pas les ressources nécéssaires pour cette action");
        }
        
    }


}
