package demeter;

import demeter.buildingDemeter.Exploitation;
import demeter.buildingDemeter.Farm;
import util.Action;
import util.Building;
import util.CantMakeThisActionException;
import util.Player;

public class PlayerDemeter extends Player{

    protected int nbRobber;

    public PlayerDemeter(String name) {
            super(name);
            this.nbRobber = 0;            
        }
    
        @Override
    public void act(Action action) throws CantMakeThisActionException {

        
        try{
            action.act();
        }
        catch(CantMakeThisActionException e){
            throw new CantMakeThisActionException("Impossible de faire cette action : " + e.getMessage());
        }
        
       
    }

    /**
     * provide the number of farms and exploitations of the player
     * @return the number of farm and exploitation
     */
    public int getNumberofFarmsAndExploitations(){
        int cpt = 0;
        for ( Building b : this.buildings){
            if (b instanceof Farm){
                cpt++;
            }
            if(b instanceof Exploitation){
                cpt  =  cpt  +  2;
            }
        }
        return cpt;
    }
    /**
     * provide the number of robbers of the player
     * @return the number of robbers
     */
    public int getNbRobber(){
        return this.nbRobber;
    }
    /**
     * adds a Robber to the player
     */
     public void addRobber(){
        this.nbRobber += 1;
    }
}
