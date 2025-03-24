package ares.buildingAres ;

import util.*;

public class Camp extends Building{
    private int wr;  

    public Camp( int wr) {
        super("Camp",wr );
        this.wr = wr;
        
    }

    @Override
    /**return true if this building can evolve
     * @return true if this building can evolve
     */
    public boolean canEvolve() {
       return false;
    }

    /**
     * provide the number of warriors of this camp
     * @return the number of warriors
     */
    public int getWarriorNumber(){
        return this.wr;
    }

    
    /**add a warrior to this building (special ares)
     * @param warr nb warrior to add
     */
    public void addWarrior(int warr){
         this.wr += warr;
         this.dimension = this.wr;
    }

    @Override
    public Building evolve(boolean cantEvolve) throws CantEvolveException {

        throw new CantEvolveException("The Camp can't evolve anymore");
    }

    @Override
    public int getMultiplier() {
       return 2;
    }

    
   
    


}