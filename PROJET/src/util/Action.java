package util;




public interface Action {

    /***
     * action main method of Action interface
     * @throws CantMakeThisActionException if the player tries to enter a wrong position or number considering the game's rules
     */
    public void act() throws CantMakeThisActionException;
    
    
    /**return the name of this action
     * @return the name of this action
     */
    public String getActionName();



    
}
