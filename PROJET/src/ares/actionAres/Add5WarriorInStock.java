package ares.actionAres;


import java.util.HashMap;
import java.util.Map;

import util.*;

import ares.PlayerAres;

public class Add5WarriorInStock implements Action {

    private GameManager g;

   
    public Add5WarriorInStock(GameManager g){
        this.g = g;
    }

    /**
     * add 5 warriors to your stock
     *@throws CantMakeThisActionException if the player does not have enough money to add 5 warrior 
     */
    @Override
    public void act() throws CantMakeThisActionException{
        
        Map<Ressources, Integer> cost = new HashMap<>();
        cost.put(Ressources.WHEAT,2);
        cost.put(Ressources.SHEEP,2);
        cost.put(Ressources.ORE,1);

        PlayerAres p1 = (PlayerAres)this.g.getCurrentPlayer();
        
        if(p1.hasEnoughMoney(cost)){
            p1.spendRessources(cost);
            p1.addWarrior(5);
            System.out.println("ajout de 5 guerriers dans le stock");
            System.out.println("Vous avez maintenant "+p1.getWarrior()+" guerriers dans votre stock");

        }

        else {
            throw new CantMakeThisActionException("Vous n'avez pas assez de ressources pour recruter 5 guerriers");
        }

    }


    @Override
    /**return the name of this action
     * @return the name of this action
     */
    public String getActionName() {
        return "ajouter 5 guerriers à son stock";
    }




}