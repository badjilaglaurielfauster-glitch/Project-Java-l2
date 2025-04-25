package ares;





import java.util.ArrayList;
import java.util.Map;

import ares.objective.Objective;
import util.*;

public class PlayerAres extends Player {

    
    protected int nbWarriors;
    protected boolean bHasSecretWeapon;
    protected Objective objective;

    public PlayerAres(String name, int nbWarriors) {
        super(name);
        this.nbWarriors = nbWarriors;
        this.bHasSecretWeapon = false;
        this.objective = null;
    }
    

    /** add warriors to the numbers of warriors for this player
     * @param quantity th number of warrior to add
     */
    public void addWarrior(int quantity) {
        nbWarriors += quantity;
    }


    /**add an objective to the player
     * @param obj the objective to add
     */
    public void setObjective(Objective obj){
        this.objective = obj;
    }


    
    /**return the objective of the player
     * @return the objective of the player
     */
    public Objective getObjective(){
        return this.objective; 
    }



    
    /**return true if the objectif is accomplished
     * @param gm the game manager to check the objective
     * @return true if the objective is accomplished, false otherwise
     */
    public boolean isObjectiveAccomplished(GameManager gm){
        if(this.objective != null){
            return this.objective.isAccomplished(this, gm);
        }
        return false;
    }
    


    /**add a warrior to the building
     * @param pos the position of the building that is getting grand the warrior
     * @param number the number of warrior to add
     */
    public void addWarriorToBuilding(Position pos, int number){
        for (Building b : buildings) {
            if (b.getPosition().equals(pos)) {
                b.addWarrior(number);
                this.nbWarriors -= number;
            }
        }
    
    }




    /** remove warrior to the number of warrior for this player
     * @param quantity the number of warrior to remove
     */
    public void removeWarrior(int quantity) {
        if (quantity >= nbWarriors) {
            nbWarriors = 0;
        } else {
            nbWarriors -= quantity;
        }
    }

    
    
    /**return the number of warrior for this player
     * @return the number of warrior for this player
     */
    public int getWarrior() {
        return nbWarriors;
    }


    /** The player chooses an action and act */
    public void act(Action action) throws CantMakeThisActionException{

        try{
            action.act();
        }
        catch(CantMakeThisActionException e){
            throw new CantMakeThisActionException("Impossible de faire cette action : " + e.getMessage());
        }
        
    }
    /**
     * provide the value wether the player has secret weapon or not
     * @return hasSecretweapon
     */
    public boolean getHasSecretWeapon(){
        return this.bHasSecretWeapon;
    }


    /**
     * sets the value of posses secret weapon to wanted value
     * @param value the value you want to set
     * 
     */
    public void setSecretWeaponValueto(boolean value){
        this.bHasSecretWeapon = value;
    }

    /**return true if the player can go to another island
     * @param gm the game manager to get access to the board
     * @return true if the player can go to another island, false otherwise
     */
    public boolean canExpandToNewIsland(GameManager gm){
    
        Map<Integer, ArrayList<Island>> detectedIslands = gm.getDetectedIslands();

        boolean hasPortOnCurrentIsland = false;

        for(ArrayList<Island> islandGroup : detectedIslands.values()){
            int playerBuildings = 0;
            boolean hasPort = false;

            for(Island tile : islandGroup){
                Building b = tile.getBuilding();

                if(b != null && b.getOwner()== this){
                    playerBuildings++;
                    if(b instanceof Port){
                        hasPort = true;
                    }
                }
            }

            if(playerBuildings > 0){
                 if(playerBuildings <2){
                    return false;
                 }

                    if(hasPort){
                        hasPortOnCurrentIsland = true;
                    }
            }
        }
        return hasPortOnCurrentIsland;
    }
     

   

    
}
