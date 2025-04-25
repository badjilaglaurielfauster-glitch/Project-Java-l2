package demeter.actionDemeter;
import util.*;
import util.listChooser.ListChooser;
import demeter.PlayerDemeter;
import demeter.buildingDemeter.Farm;

import java.util.HashMap;
import java.util.List;
import java.util.Map;





public class BuildFarm implements Action {

    private GameManager gamemanager;

    public BuildFarm(GameManager gameManager){
        this.gamemanager = gameManager;
    }
    
    @Override
    /**
     * Method to Return the name of the action with his price
     * @return a string with the name and the price of the action
     */
    public String getActionName(){
        return "Construire une ferme (coût : 1 bois / 1 minerai)";
    }

     /**return the position choosen by the player
     * @param list the listChooser
     * @return the list choosen by the player
     */
    public Position choosePosition(ListChooser list){

        List<Position> poses = this.gamemanager.getBoard().getPositions();

        if(poses.isEmpty()){
            return null;
        }
        System.out.println("===Choisiseez une position pour la ferme");
        for(int i=0;i<poses.size();i++){
            Position test = poses.get(i);
            System.out.println("[ "+ (i+1)+ ". ("+test.getX()+","+test.getY()+") ]");
        }
        String res = "Sélectionnez une position pour la ferme :";
        Position pos = list.choose(res, poses);
        
        return pos;
    }




    @Override
    /**
     * method to verify if the action is possible to do and do the action if it's possible
     * @throws CantMakeThisActionException if the current player don't have enough ressources 
     */
    public void act() throws CantMakeThisActionException {

        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.ORE,1);

        PlayerDemeter p1 =  (PlayerDemeter)this.gamemanager.getCurrentPlayer();


        if(!p1.hasEnoughMoney(cost)){
            throw new CantMakeThisActionException("Pas assez de ressources pour la construction de la ferme");
        }

        ListChooser list =this.gamemanager.getConsoleChoose();

        Position pos = this.choosePosition(list);

        if(pos==null){
            throw new CantMakeThisActionException ("Aucune possibilité de construction ici la position choisie est invalide");
        }

        try {

            Farm farm = new Farm(1);
            farm.setOwner(p1);
            farm.setPosition(pos);
            this.gamemanager.setBuildingAtPosition(farm, pos.getX(), pos.getY());
            p1.addBuilding(farm);
            p1.spendRessources(cost);
            System.out.println("Ferme construite avec succes");
        } catch (Exception e) {
            throw new CantMakeThisActionException("Action annulée");
        }

    }




}
