package util;
import java.lang.*;
import java.util.*;

import ares.buildingAres.Camp;

public class GameMain {

    public static void main(String[] args) {
        GameManager gManager = new GameManager(null, null);
        gManager.getBoard().trucBoard();
        gManager.getBoard().display();
        System.out.println("\n");
        gManager.printAllPricesBuilds();
        gManager.setBuildingAtPosition(new Port(), 3, 4);
        gManager.setBuildingAtPosition(new Camp(2), 5, 6);
        gManager.setBuildingAtPosition(new Port(), 2, 2);
        gManager.setBuildingAtPosition(new Port(), 1,1);


        


    
    }
    
}
