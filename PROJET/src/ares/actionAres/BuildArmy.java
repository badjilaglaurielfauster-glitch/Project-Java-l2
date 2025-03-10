package ares.actionAres;

import java.util.HashMap;

import ares.PlayerAres;
import util.*;
import java.util.*;
import java.util.Scanner;

public class BuildArmy implements Action{

    private GameManager g;

    public BuildArmy(GameManager g){
        this.g = g;
    }
      






    @Override
    public void act() {
        
        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.SHEEP,1);
        cost.put(Ressources.WHEAT,1);

        PlayerAres p1 =  (PlayerAres)this.g.getCurrentPlayer();

        if(p1.hasEnoughMoney(cost)&& p1.getWarrior()>0){
            System.out.println("Selectionnez une position dans le plateau");

        }


        

        
        
    }

    @Override
    /**return the name of this action */
    public String getActionName() {
       return "Construire une armée";
    }
    
}
