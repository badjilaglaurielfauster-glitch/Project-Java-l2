package ares.actionAres;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


import ares.PlayerAres;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;
import util.*;

public class UpgradeArmyInCamp implements Action {
    private GameManager g;

    public UpgradeArmyInCamp(GameManager g){
        this.g = g;

}

    @Override
    public void act() throws CantMakeThisActionException {
        Map<Ressources, Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,2);
        cost.put(Ressources.ORE,3);

        PlayerAres p1 = (PlayerAres)this.g.getCurrentPlayer();
        
        if(p1.hasEnoughMoney(cost)){
            p1.spendRessources(cost);
            System.out.println("Selectionnez une position dans le plateau");
            System.out.println("Quel est la coordonnée de X voulu pour votre action ?");
            @SuppressWarnings("resource")
            Scanner scanner1 = new Scanner(System.in);
            int valueX = scanner1.nextInt();

            System.out.println("Quel est la coordonnée de Y voulu pour votre action ?");
            @SuppressWarnings("resource")
            Scanner scanner2 = new Scanner(System.in);
            int valueY = scanner2.nextInt();

            Position pos = new Position(valueX, valueY);

            Island selectedTiles =  this.g.getBoard().getIsland(pos);

            if(selectedTiles.getBuilding() instanceof Army){
                Army army = (Army) selectedTiles.getBuilding();

                if(army.canEvolve()){
                    try{
                        Camp camp = (Camp) army.evolve();
                        p1.removeBuilding(army);
                        p1.addBuilding(camp);
                    }
                    catch(Exception CantMakeThisActionException){
                        throw new CantMakeThisActionException("\"Aucune armée à cette position, amélioration impossible.");
                    }
                    
                }
                System.out.println("Amélioration réussie ! L'armée est maintenant un camp.");
                

            



 
            }
        }
            

            

}
            

    



    @Override
    public String getActionName() {
        return "positionner des guerriers dans une armée ou un camp ";
    }
    
}

