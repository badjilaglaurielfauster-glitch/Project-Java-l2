package ares.buildingAres;


import ares.WarriorMinimumException;
import util.*;


public class Army extends MilitaryBuilding{
    private int wr;

    public Army(int wr) throws WarriorMinimumException{
        super("Army",wr);
        if (wr < 1) {
            throw new WarriorMinimumException("1 warrior minimum to build an army");
        }
        this.wr = wr;
    }

    /**
     * return true if this building can evolve
     * @return boolean
     */
    public boolean canEvolve(){
     return this.wr >= 5  ;        

    }

    /**
     * return the number of warrior of this Army
     * @return the nummber of warriors
     * 
     */
    public int getWarriorNumber(){
        return this.wr;
    }


    /**
     * sets the camp value to the wanted value
     * @param value the wanted value
     */
    public void setWarriorValue(int value){
        this.wr = value;
    }

    
    
    /**add a warrior to this building (special ares)
     * @param warr nb warrior to add
     */
    public void addWarrior(int warr){
        if(this.wr + warr <=5){
            this.wr += warr;
          this.dimension = this.wr;

        }
        else{
            System.out.println("La dimension de l'armée ne peut pas depasser 5");
        }
    }


    /**
     * this building evolve if canEvolve is true
     * @return new Camp if can evlove is true
    */
    public Building evolve(boolean playerhasRessources) throws CantEvolveException{
        if (this.canEvolve() || playerhasRessources){
            return new Camp(wr);
        }
         throw new CantEvolveException("This building cannot evolve");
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
