package ares.objective;

import java.util.ArrayList;

import ares.PlayerAres;

import util.GameManager;
import util.Island;

public class IslandConquestObjective implements Objective {


    @Override
    public boolean isAccomplished(PlayerAres player, GameManager gm) {
        int ownsIsland = 0;
       for(ArrayList<Island> island : gm.getDetectedIslands().values()){
        boolean ownsAll = true;
            for(Island tile : island){
                if(tile.getBuilding() == null || tile.getBuilding().getOwner() != player){

                    ownsAll = false;
                    break;
                }
            }
            if(ownsAll){
                ownsIsland++;
            }

            if(ownsIsland >= 2){
                return true;
            }
            
        }
        return false;
    }

    @Override
    public String getDescription() {
        return "Control at least 2 entire islands on the board.";
    }
    
}
