package ares;

import util.*;

public class Army {

    private int WarriorEngaged ;
    static int ArmyNumber = 0;
    private Position position;
    static final int MINIMUM = 1;
    

    public Army(Position position,int warrior) throws WarriorMinimumException{
        ArmyNumber ++;
        this.position = position;
        if (warrior >= MINIMUM){
            this.WarriorEngaged = warrior;
        } 
        else {
        throw new WarriorMinimumException("One warrior required to create an army");
        }
    }




}
