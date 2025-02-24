package ares;




import ares.buildingAres.Army;
import ares.buildingAres.Camp;
import demeter.BuildingDemeterTest;
import util.*;

public class PlayerAres extends Player {

    
    private int nbWarriors;

    public PlayerAres(String name, int nbWarriors) {
        super(name);
        this.nbWarriors = nbWarriors;
    }
    

    /** add warriors to the numbers of warriors for this player
     * @param quantity th number of warrior to add
     */
    public void addWarrior(int quantity) {
        nbWarriors += quantity;
    }
    


    /**add a warrior to the building
     * @param warr the number of warrior to add
     */
    public void addWarriorToBuilding(Position pos, int number){
        for (Building b : buildings) {
            if (b instanceof Camp && b.getPosition().equals(pos)) {
                ((Army) b).addWarrior(number);
             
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

    //public int getWarriorEngaged(int armyNumberWanted){
       

        

    //}
   
    
    /**return the number of warrior for this player
     * @return the number of warrior for this player
     */
    public int getWarrior() {
        return nbWarriors;
    }


    /** The player chooses an action and act */
    public void act(Action action) {
        
    }

   

    
}
