package ares.buildingAres;

import ares.WarriorMinimumException;
import util.Building;
import util.CantEvolveException;

public abstract class MilitaryBuilding extends Building {



    protected int wr;

    public MilitaryBuilding(String type,int wr){
        super(type, wr);
        this.wr = wr;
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

    /**
     * the multiplier of the bonus for an army on a tiles
     * @return the multiplier
    */
    @Override
    public abstract int getMultiplier();
    
}
