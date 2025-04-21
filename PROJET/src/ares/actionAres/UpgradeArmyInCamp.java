package ares.actionAres;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



import ares.PlayerAres;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;
import util.*;
import util.listChooser.ListChooser;

public class UpgradeArmyInCamp implements Action {
    private GameManager g;
   

    public UpgradeArmyInCamp(GameManager g){
        this.g = g;

    }


    /**return the position choosen by the user
     * @param list the listChooser
     * @return the position given by the user
     */
    Position choosePosition(ListChooser list){

        List<Position> poses = this.g.getPositionByType(Army.class);

        if(poses.isEmpty()){
            return null;
        }

        List<Position> poses2 = new ArrayList<>();
        for(Position p : poses){
            Island island = this.g.getBoard().getIsland(p);
            if(island.getBuilding().getOwner() == this.g.getCurrentPlayer()){
                poses2.add(p);
            }
        }

        System.out.println("===Choisissez une armée a faire evoluer===");
        for(int i=0;i<poses2.size();i++){
            Position test = poses2.get(i);
            System.out.println("[ "+(i+1)+". - "+"("+test.getX()+","+test.getY()+") ]");

        }

        String res ="Selectionnez une position avec une armée :";
        Position pos = list.choose(res, poses2);
        return pos;
    }




    
    





    @Override
    /** replace an army with a camp 
     * @return replace an army with a camp no matter how many warriors are in the army
     */
    public void act() throws CantMakeThisActionException {

        Map<Ressources, Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,2);
        cost.put(Ressources.ORE,3);

        PlayerAres p1 = (PlayerAres)this.g.getCurrentPlayer();

        if(!p1.hasEnoughMoney(cost)){
            throw new CantMakeThisActionException("pas assez de ressources pour cette action");

        }

        ListChooser list = this.g.getConsoleChoose();

        Position pos = this.choosePosition(list);

        if(pos == null){
            throw new CantMakeThisActionException("Aucune armée a la position choisie");
        }


        Island ile = this.g.getBoard().getIsland(pos);

        if(ile.getBuilding() instanceof Army && ile.getBuilding().getOwner() == p1){

            Army army = (Army) ile.getBuilding();

            
            try {
                Camp camp = (Camp) army.evolve(p1.hasEnoughMoney(cost));
                p1.removeBuilding(army);
                this.g.setBuildingAtPosition(camp, pos.getX(), pos.getY());
                camp.setOwner(p1);
                camp.setPosition(pos);
                p1.addBuilding(camp);
                p1.spendRessources(cost);
                System.out.println("Vous avez gait evolue un batiment en position ("+pos.getX()+","+pos.getY()+")");
            } catch (Exception e) {
                throw new CantMakeThisActionException("Évolution impossible.");
            }
        }
        else{
            
            throw new CantMakeThisActionException("Cette position ne contient pas une armée appartenant à ce joueur.");
        }      
            }
        
            

            
    @Override
    /**return the name of this action
     * @return the name of this action
     */
    public String getActionName() {
        return "positionner des guerriers dans une armée ou un camp ";
    }
    
}

