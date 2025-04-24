package ares.objective;

import ares.PlayerAres;
import util.Building;
import util.GameManager;

public class WarriorCountObjective implements Objective {
    private int requiredWarriors;


    public WarriorCountObjective(int requiredWarriors) {
        this.requiredWarriors = requiredWarriors;
        
    }

    @Override
    public boolean isAccomplished(PlayerAres player, GameManager gm) {
        
       int currentWarriors = 0;
        for(Building b : player.getBuildings()){
            currentWarriors += b.getDimension();

        }
        return currentWarriors >= requiredWarriors;


    }

    @Override
    /**return the description of this objective
     * @return the description of this objective
     */
    public String getDescription() {
        return "possédez au moins " + requiredWarriors + " soldats dans votre equipe.";
    }

    
    
}
