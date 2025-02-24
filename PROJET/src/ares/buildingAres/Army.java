package ares.buildingAres;


import ares.WarriorMinimumException;
import util.*;


public class Army extends Building{
    private int wr;

    public Army(int wr) throws WarriorMinimumException{
        if (wr < 1) {
            throw new WarriorMinimumException("1 warrior minimum to build an army");
        }
        else {
            super("Army",wr);
        }
    }

    /**
     * return true if this building can evolve
     * @return boolean
     */
    public boolean canEvolve(){
     return this.wr > 5 ;        

    }


    /**
     * this building evolve if canEvolve is true
     * @return new Camp if can evlove is true
    */
    public Building evolve(){
        if (this.canEvolve()){
            return new Camp(wr);
        }
                return null;
    }

    /**
     * the multiplier of the bonus for an army on a tiles
     * @return 1 
    */
    @Override
    public int getMultiplier() {
       return 1;
    }
    
    




}
