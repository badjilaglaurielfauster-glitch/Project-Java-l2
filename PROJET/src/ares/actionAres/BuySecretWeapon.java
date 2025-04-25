package ares.actionAres;

import java.util.HashMap;


import ares.PlayerAres;
import util.CantMakeThisActionException;
import util.GameManager;
import util.Ressources;

import util.*;

public class BuySecretWeapon implements Action {
    
    private GameManager gManager;

    public BuySecretWeapon(GameManager gManager){
        this.gManager = gManager;
    } 
    /**
     * gives a secret weapon to the player if he has enough money if not throws CantMakeThisActionException
     */
    public void act() throws CantMakeThisActionException{
        PlayerAres currentPlayer  = (PlayerAres)this.gManager.getCurrentPlayer();
        HashMap<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.ORE,1);
        cost.put(Ressources.WOOD,1);
        if(!currentPlayer.getHasSecretWeapon()){
            if (currentPlayer.hasEnoughMoney(cost)){
                currentPlayer.spendRessources(cost);
                currentPlayer.setSecretWeaponValueto(true);
                System.out.println("Vous avez acheté une arme secrete");
            } 
            else{
                throw new CantMakeThisActionException("vous n'avez pas l'argent nescessaire pour acheter l'arme secrete");
            }
        }

        else{
            throw new CantMakeThisActionException("vous avez deja l'arme secrete");
        }  

    } 

    /**
     * provide the name of the action
     */
    public String getActionName(){
        return "BuySecretWeapon( 1 ORE , 1 WOOD)";
    } 
}
