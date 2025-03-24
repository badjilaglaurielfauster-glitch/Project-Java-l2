package demeter;

import util.Action;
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

    public int getNbRobber(){
        return this.nbRobber;
    }
    
     public void addRobber(){
        this.nbRobber += 1;
    }
}
