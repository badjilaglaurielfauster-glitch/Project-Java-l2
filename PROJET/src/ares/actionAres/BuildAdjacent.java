package ares.actionAres;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import ares.*;
import ares.buildingAres.*;
import util.*;
import util.listChooser.ListChooser;

public class BuildAdjacent implements Action{

    private GameManager gameManager;

    public BuildAdjacent(GameManager gameManager){
        this.gameManager = gameManager;
    }


    @Override
    public void act() throws CantMakeThisActionException{
        ListChooser list = this.gameManager.getConsoleChoose();

        MilitaryBuilding building = this.obtainPlayerBuildingWanted(list);

        Position position = this.chooseAdjacentPosition(building, list);
        int nbWarriors = this.chooseNumberOfWarrior(list);

        try {
            Army army = new Army(nbWarriors);
            this.buildMilitaryBuilding(army, position);
        } catch (WarriorMinimumException e) {
            System.out.println("Erreur : " + e.getMessage());
            throw new CantMakeThisActionException("Erreur lors de la construction de l'armée : " + e.getMessage());
        }

    }


    private MilitaryBuilding obtainPlayerBuildingWanted(ListChooser list) throws CantMakeThisActionException{
        List<MilitaryBuilding> buildings = new ArrayList<>();
        for(Building b : this.gameManager.getCurrentPlayer().getBuildings()){
            if(b instanceof Army || b instanceof Camp){
                buildings.add((MilitaryBuilding) b);
            }
        }
        if(buildings.isEmpty()){
            throw new CantMakeThisActionException("No military building available for the player");

        }

        System.out.println("Choisissez un Camp ou une Armée à proximité duquel construire :");
        for(int i=0; i<buildings.size();i++){
            Building test = buildings.get(i);
            System.out.println((i+1)+test.getType()+" en position ("+test.getPosition().getX()+","+test.getPosition().getY()+")");
        }
        return list.choose("Sélectionnez un bâtiment militaire :",buildings);


    }

    /**The player can choose a valid and adjacent position
     * @param list the listChooser
     * @param building the building to reference to search the adjacent positions
     * @return the position choosen by the player
     * @throws CantMakeThisActionException if the player cannot choose a position
     */
    private Position chooseAdjacentPosition(MilitaryBuilding building, ListChooser list) throws CantMakeThisActionException{
        List<Position> poses = this.getAdjacentEnemyPositions(building);

        if(poses.isEmpty()){
            throw new CantMakeThisActionException("No valid position for the building");
        }
        System.out.println("===Choisiseez une position adjacente pour l'armée===");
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

    /**Build a military building and add it to the player's building
     * @param building the building to be placed
     * @param position the position where the building will be placed
     * @throws CantMakeThisActionException if the building cannot be placed at this position
     */
    private void buildMilitaryBuilding(MilitaryBuilding building, Position position) throws CantMakeThisActionException{

        if(! this.gameManager.getBoard().isValidPosition(position.getX(), position.getY())){
            throw new CantMakeThisActionException("Invalid position for the building");
        }
        if(this.gameManager.getBoard().getIslandAtPostion(position.getX(), position.getY()).getBuilding() != null){
            throw new CantMakeThisActionException("There is already a building at this position");
        }
        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.SHEEP,1);
        cost.put(Ressources.WHEAT,1);

        
        if(!this.gameManager.getCurrentPlayer().hasEnoughMoney(cost) || ((PlayerAres) this.gameManager.getCurrentPlayer()).getWarrior() <=0){
            throw new CantMakeThisActionException("Pas assez de ressources ou de guerriers disponibles.");
        }


        this.gameManager.getCurrentPlayer().addBuilding(building);
        this.gameManager.setBuildingAtPosition(building, position.getX(), position.getY());
        building.setPosition(position);
        building.setOwner(this.gameManager.getCurrentPlayer());
        this.gameManager.getCurrentPlayer().spendRessources(cost);

    }


    /**return the list of adjacent valid positions
     * a position is valid if it is not occupied by a building and is not out of the board
     * @param building the building to be placed
     * @return the list of adjacent valid positions
     */
    private List<Position> getAdjacentEnemyPositions(MilitaryBuilding building){
        List<Position> adjacentPositions = new ArrayList<>();
        Position buildingPosition = building.getPosition();
        Board board = this.gameManager.getBoard();

        for(Direction d : Direction.values()){
            int nX = buildingPosition.getX() + d.getDirX();
            int nY = buildingPosition.getY() + d.getDirY();

            Island ile = board.getIslandAtPostion(nX, nY);

            if(board.isValidPosition(nX, nY) && ile.getBuilding() == null && !ile.getType().equals("SeaTile") ){
                adjacentPositions.add(new Position(nX, nY));
            }
        }
        return adjacentPositions;
        
    }


    @Override
    /**return the name of this action
     * @return the name of this action
     */
    public String getActionName() {
        return "BuildAdjacent";
    }












    
}
