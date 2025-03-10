package util;




public interface Action {

    /**the method act */
    public void act() throws CantMakeThisActionException;
    
    
    /**return the name of this action
     * @return the name of this action
     */
    public String getActionName();



    
}
