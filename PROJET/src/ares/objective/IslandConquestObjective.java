package ares.objective;

import java.util.ArrayList;

import ares.PlayerAres;

import util.GameManager;
import util.Island;

public class IslandConquestObjective implements Objective {


    @Override
    public boolean isAccomplished(PlayerAres player, GameManager gm) {
        ArrayList<Integer> controlledIslandSizes = new ArrayList<>();

    for (ArrayList<Island> island : gm.getDetectedIslands().values()) {
        boolean ownsAll = true;

        for (Island tile : island) {
            if (tile.getBuilding() == null || tile.getBuilding().getOwner() != player) {
                ownsAll = false;
                break;
            }
        }

        if (ownsAll) {
            controlledIslandSizes.add(island.size());
        }
    }

    if (controlledIslandSizes.size() < 2) {
        return false;
    }

    // Maintenant, on vérifie les contraintes
    for (int i = 0; i < controlledIslandSizes.size(); i++) {
        for (int j = i + 1; j < controlledIslandSizes.size(); j++) {
            int size1 = controlledIslandSizes.get(i);
            int size2 = controlledIslandSizes.get(j);

            // Cas 1 : aucune île de taille 2 => valide
            if (size1 > 2 && size2 > 2) return true;

            // Cas 2 : une île est de taille 2, l'autre doit être ≥ 4
            if ((size1 == 2 && size2 >= 4) || (size2 == 2 && size1 >= 4)) return true;

         
        }
    }

    return false;
}
       
    

    @Override
    public String getDescription() {
        return "Control at least 2 entire islands on the board.";
    }
    
}
