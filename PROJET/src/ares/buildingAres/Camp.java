package ares.buildingAres ;

import util.*;

public class Camp extends Building{

    public Camp(Position position, int wr) {
        super("Camp", position,wr );
        
    }

    @Override
    public boolean canEvolve() {
       return false;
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