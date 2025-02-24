package ares.buildingAres ;

import util.*;

public class Camp extends Building{

    public Camp( int wr) {
        super("Camp",wr );
        
    }

    @Override
    /**return true if this building can evolve
     * @return true if this building can evolve
     */
    public boolean canEvolve() {
       return false;
    }

    
    /**add a warrior to this building (special ares)
     * @param warr nb warrior to add
     */
    public void addWarrior(int warr){
         super.dimension += warr;
    }

    @Override
    public Building evolve() throws CantEvolveException {

        throw new CantEvolveException("The Camp can't evolve anymore");
    }

    @Override
    public int getMultiplier() {
       return 2;
    }

    
   
    


}