package util;

public class Port extends Building {

    public Port(){
        super("Port",0);
    }

     /**return true if this Building can evolve
     * @return true if the building can evolve
     */
    public boolean canEvolve(){
        return false;
    }

    @Override
    public Building evolve() throws CantEvolveException {
        
        throw new CantEvolveException("The Port can't evolve");
    }

    @Override
    public int getMultiplier() {
        return 0;
    }



    



    
}
