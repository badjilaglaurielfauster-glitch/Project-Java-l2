package demeter.actionDemeter;
import java.util.HashMap;
import java.util.Map;

import demeter.PlayerDemeter;
import util.Action;
import util.CantMakeThisActionException;
import util.GameManager;
import util.Ressources;

public class BuyRobber implements Action {

    private GameManager gamemanager;

    /*
     * Constructor of the class 
     */
    public BuyRobber(GameManager g){
        this.gamemanager = g ;
    }
    
    @Override
    /**
     * Method to Return the name of the action with his price
     * @return a string with the name and the price of the action
     */
    public String getActionName() {
        return "Acheter un voleur (coût : 1 minerai / 1 bois / 1 blé )";
    }

    @Override
    /**
     * method to verify if the action is possible to do and do the action if it's possible
     */
    public void act() throws CantMakeThisActionException {
        

        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.ORE,1);
        cost.put(Ressources.WHEAT,1);

        PlayerDemeter p1 =  (PlayerDemeter)this.gamemanager.getCurrentPlayer();

        if(p1.hasEnoughMoney(cost)){
            try{
                this.gamemanager.addRobberTo();
                p1.spendRessources(cost);
                System.out.println("Vous avez achetez un voleur");
            }
            catch (Exception CantMakeThisActionException) {
                throw new UnsupportedOperationException("Vous n'avez pas les ressources nécéssaires pour cette action");
            }
        }

    }

}
