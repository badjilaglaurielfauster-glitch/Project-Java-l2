package demeter.actionDemeter;
import util.*;
import demeter.*;
import java.util.Scanner;


public class BuildFarm implements Action {


    /**
     * Constructor of the action BuildFarm
     */
    public BuildFarm(){

    }

    
    /**
     * Method to Return the name of the action with his price
     * @return a string with the name and the price of the action
     */
    public String getActionName(){
        return "Construire une ferme (coût : 1 bois / 1 minerai)";
    }


    /**
     * method to verify if the action is possible to do and do the action if it's possible
     * @param player the player who want build a farm.
     * @param position the position wanted for the creation of the farm
     */
    public void act(PlayerDemeter player) throws CantMakeThisActionException {
        
        
    }

















}
