package ares.objective;

import ares.PlayerAres;
import util.GameManager;

public interface Objective {

    /**return true if the player has accomplished his objective
     * @param player the player to check
     * @param gm the game manager to check
     * @return true if the player has accomplished his objective, false otherwise
     */
    public boolean isAccomplished(PlayerAres player, GameManager gm);



    /**return the description of the objective
     * @return the description of the objective
     */
    public String getDescription();
    
}
