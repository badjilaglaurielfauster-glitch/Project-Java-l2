package ares.objective;

import ares.PlayerAres;
import util.Board;
import util.Building;
import util.GameManager;
import util.Island;

public class TileConquestObjective implements Objective {
    private int requiredTiles;
    private int conqueredTiles;

    public TileConquestObjective(int requiredTiles) {
        this.requiredTiles = requiredTiles;
    }

    @Override
    public boolean isAccomplished(PlayerAres player, GameManager gm) {
        Board board = gm.getBoard();
        int rows = board.getRows();
        int cols = board.getColumns();

        int conqueredTiles = 0;

        for(int i=0;i<rows;i++){
            for(int j=0;j<cols;j++){
                Island island = board.getIslandAtPostion(i, j);
                Building building = island.getBuilding();
                if(building != null && building.getOwner() == player){
                    conqueredTiles++;
                }
               
            }
        }
        return conqueredTiles >= requiredTiles;
        
    }

    @Override
    public String getDescription() {
        return "Control " + requiredTiles + " tiles on the board.";
    }





    
   
}
