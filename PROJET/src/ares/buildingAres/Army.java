package ares.buildingAres;


import util.*;


public class Army extends Building{
    private int wr;

    public Army(int wr, Position position){
        super("Army",position,wr);
    }


    /**return true if this building can evolve */
    public boolean canEvolve(){
     return this.wr > 5 ;        

    }


    /**this building evolve */
    public Building evolve(){
        if (this.canEvolve()){
            return new Camp(position,wr);
        }
                return null;
    }


    @Override
    public int getMultiplier() {
       return 1;
    }
    
    




}
