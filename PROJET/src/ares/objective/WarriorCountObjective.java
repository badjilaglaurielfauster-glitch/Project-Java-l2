package ares.objective;

import ares.PlayerAres;
import util.Building;
import util.GameManager;

public class WarriorCountObjective implements Objective {
    private int requiredWarriors;
    private int currentWarriors;

    public WarriorCountObjective(int requiredWarriors) {
        this.requiredWarriors = requiredWarriors;
        this.currentWarriors = 0;
    }

    @Override
    public boolean isAccomplished(PlayerAres player, GameManager gm) {
        
       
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
        return "Have at least " + requiredWarriors + " warriors in your team.";
    }

    
    
}
