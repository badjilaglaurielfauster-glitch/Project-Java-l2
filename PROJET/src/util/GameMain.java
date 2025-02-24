package util;
import java.lang.*;
import java.util.*;
import util.GameManager;

import ares.buildingAres.Camp;
import demeter.PlayerDemeter;

public class GameMain {

    public static void main(String[] args) {
        GameManager gManager = new GameManager(new PlayerDemeter("player1"), new PlayerDemeter("player2"));
        gManager.getBoard().trucBoard();
        gManager.getBoard().display(true);
        System.out.println("\n");
        gManager.printAllPricesBuilds();
        Random randomPos = new Random();
        
        for (int i = 0 ;i<10;i++){
            int posX = randomPos.nextInt(10);
            int posY = randomPos.nextInt(10);
            try{
                gManager.setBuildingAtPosition(new Port(),posX ,posY);

            }
            catch(CantPutBuildingAtThisPositionException e){
                System.out.println("exeption ici : " + posX + "  " + posY);
            }

        }
        for (int i = 0 ;i<10;i++){
            int posX = randomPos.nextInt(10);
            int posY = randomPos.nextInt(10);
            try{
                gManager.setBuildingAtPosition(new Camp(1),posX ,posY);

            }
            catch(CantPutBuildingAtThisPositionException e){
                System.out.println("exeption ici : " + posX + "  " + posY);
            }

        }

        System.out.println(gManager.getCurrentPlayer().getBuildings());

        for (Building building : gManager.getCurrentPlayer().getBuildings()){
            System.out.println(building.getPosition().getX() + " " +building.getPosition().getY() );
        }


    
    }
    
}
