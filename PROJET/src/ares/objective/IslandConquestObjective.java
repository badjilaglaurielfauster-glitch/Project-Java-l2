package ares.objective;

import java.util.ArrayList;

import ares.PlayerAres;

import util.GameManager;
import util.Island;

public class IslandConquestObjective implements Objective {

    @Override
    public boolean isAccomplished(PlayerAres player, GameManager gm) {
       for(ArrayList<Island> island : gm.getDetectedIslands().values()){
        boolean ownsAll = true;
            for(Island tile : island){
                if(tile.getBuilding() != null || tile.getBuilding().getOwner() != player){

                    ownsAll = false;
                    break;
                }
            }
            if(ownsAll){
                return true;
            }
            
        }
        return false;
    }

    @Override
    public String getDescription() {
        return "Controler an entire island on the board.";
    }
    
}
