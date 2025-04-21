package ares.actionAres;

import ares.PlayerAres;
import ares.buildingAres.Army;
import util.*;
import util.listChooser.ListChooser;

import java.util.*;

public class BuildArmy implements Action{

    private GameManager g;
   

    public BuildArmy(GameManager g){
        this.g = g;
       
    }


    /**return the position choosen by the player
     * @param list the listChooser
     * @return the list choosen by the player
     */
    public Position choosePosition(ListChooser list){

        List<Position> poses = this.g.getBoard().getPositions();

        if(poses.isEmpty()){
            return null;
        }
        System.out.println("===Choisiseez une position pour l'armée");
        for(int i=0;i<poses.size();i++){
            Position test = poses.get(i);
            System.out.println("[ "+ (i+1)+ ". ("+test.getX()+","+test.getY()+") ]");
        }
        String res = "Sélectionnez une position pour l'armée :";
        Position pos = list.choose(res, poses);
        
        return pos;
    }



    /**return the number of warriors choosen by the user for this army
     * @param list the listchooser
     * @return the number of warriors choosen by the user
     */
    public int chooseNumberOfWarrior(ListChooser list){

        List<Integer> warriors = Arrays.asList(1,2,3,4,5);
        System.out.println("Choisissez le nombre de guerriers dans l'armée");

        String res = "Combien de guerriers voulez-vous dans cette armée ?(entre 1 et 5)";
        int nbwarriors = list.choose(res, warriors);

        return nbwarriors;

    }

    
    /**return true if the player has a port
     * @return true if the player has a port
     */
    public boolean hasPort(){
        for(Building b : this.g.getCurrentPlayer().getBuildings()){
            if(b instanceof Port){
                return true;
            }
        }
        return false;
    }
      
    

    




    @Override
    /**the player acts this action
     * @throws CantMakeThisActionException
     */
    public void act() throws CantMakeThisActionException {
        
        
        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.SHEEP,1);
        cost.put(Ressources.WHEAT,1);

        PlayerAres p1 =  (PlayerAres)this.g.getCurrentPlayer();
        Board b = this.g.getBoard();


        if(!p1.hasEnoughMoney(cost) || p1.getWarrior() <=0){
            throw new CantMakeThisActionException("Pas assez de ressources ou de guerriers disponibles.");
        }

        ListChooser list = this.g.getConsoleChoose();

        Position pos = this.choosePosition(list);

        if(pos == null){
            throw new CantMakeThisActionException("Aucune position valide disponible pour l'armée.");
        }
        Island target = b.getIsland(pos);

        //Test pour l'extension de l'ile
        this.g.DetectAllIslands();
        int islandId = this.g.getIslandIdFromTile(target);
        boolean alreayHave = this.g.doesPlayerOwnIsland(p1, islandId);

        if(!alreayHave){
           
            if(!this.hasPort()){
                throw new CantMakeThisActionException("Tu dois avoir au moins un port pour construire sur une nouvelle île.");
            }

            if(!this.g.hastwoBuildings(p1)){
                throw new CantMakeThisActionException("Tu dois avoir au moins deux batiments sur l'ile actuelle pour construire sur une nouvelle île.");
            }
        }




        

        int nbwarriors = this.chooseNumberOfWarrior(list);

        if(nbwarriors<1 || nbwarriors>5){
            throw new CantMakeThisActionException("Erreur sur le nombre de guerriers a ajouté dans le camp");
        }

        try {
            Army army = new Army(nbwarriors);
            army.setOwner(p1);
            army.setPosition(pos);
            this.g.setBuildingAtPosition(army, pos.getX(), pos.getY());
            p1.addBuilding(army);
            p1.spendRessources(cost);
            System.out.println("Vous avez construit une armée");
        } catch (Exception e) {
            throw new CantMakeThisActionException("Erreur lors de la création de l'armée.");
        }
       
        }

      

    @Override
    /**return the name of this action
     * @return the name of this action with the cost
     */
    public String getActionName() {
       return "Construire une armée (cout : 1 blé, 1 mouton, 1 bois)";
    }
    
}
