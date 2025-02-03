package ares;

import java.lang.reflect.Array;
import java.util.ArrayList;

import ares.buildingAres.Army;
import util.*;

public class PlayerAres extends Player {

    
    private int nbWarriors;

    public PlayerAres(String name, int nbWarriors) {
        super(name);
        this.nbWarriors = nbWarriors;
    }

    public void addWarrior(int quantity) {
        nbWarriors += quantity;
    }

    public void removeWarrior(int quantity) {
        if (quantity >= nbWarriors) {
            nbWarriors = 0;
        } else {
            nbWarriors -= quantity;
        }
    }

    //public int getWarriorEngaged(int armyNumberWanted){
       

        

    //}
   
    

    public int getWarrior() {
        return nbWarriors;
    }

    public void act(Action action) {
        
    }

   

    
}
