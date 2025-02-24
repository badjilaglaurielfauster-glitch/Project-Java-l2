package util;

import java.util.Random;

import ares.buildingAres.Camp;
import demeter.PlayerDemeter;
import demeter.buildingDemeter.Exploitation;
import demeter.buildingDemeter.Farm;

public class Livrable2 {

    public static void main(String[] args) {
        GameManager gManager = new GameManager(new PlayerDemeter("player1"), new PlayerDemeter("player2"));
        gManager.getBoard().trucBoard();
        gManager.getBoard().display(true);
        System.out.println("\n");
        gManager.printAllPricesBuilds();
        Random randomPos = new Random();
        

        System.out.println("tentatives de poses de ports sur la grille de maniere aleatoire  : ");
        System.out.println();
        for (int i = 0 ;i<10;i++){
            int posX = randomPos.nextInt(10);
            int posY = randomPos.nextInt(10);
            try{
                gManager.setBuildingAtPosition(new Port(),posX ,posY);


            }
            catch(CantPutBuildingAtThisPositionException e){
                /*System.out.println("la tentative de pose de port a la position : ( " + posX + "  " + posY + ") a echouée pour cause de : " + e.getMessage());*/
            }

        }
        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println();


        System.out.println("tentatives de poses de camps sur la grille de maniere aleatoire  : ");

        for (int i = 0 ;i<10;i++){
            int posX = randomPos.nextInt(10);
            int posY = randomPos.nextInt(10);
            try{
                gManager.setBuildingAtPosition(new Camp(1),posX ,posY);

            }
            catch(CantPutBuildingAtThisPositionException e){
                /*System.out.println("la tentative de pose de camp a la position : ( " + posX + "  " + posY + ") a echouée pour cause de : " + e.getMessage());*/
            }

        }

        System.out.println();
        System.out.println();

        System.out.println("tentatives de poses de fermes sur la grille de maniere aleatoire  : ");

        for (int i = 0 ;i<15;i++){
            int posX = randomPos.nextInt(10);
            int posY = randomPos.nextInt(10);
            try{
                gManager.setBuildingAtPosition(new Farm(1),posX ,posY);

            }
            catch(CantPutBuildingAtThisPositionException e){
                /*System.out.println("la tentative de pose de farm a la position : ( " + posX + "  " + posY + ") a echouée pour cause de : " + e.getMessage());*/
            }
        }
        System.out.println("tentatives de poses d'exploitation sur la grille de maniere aleatoire  : ");

        for (int i = 0 ;i<15;i++){
            int posX = randomPos.nextInt(10);
            int posY = randomPos.nextInt(10);
            try{
                gManager.setBuildingAtPosition(new Exploitation(1),posX ,posY);

            }
            catch(CantPutBuildingAtThisPositionException e){
                /*System.out.println("la tentative de pose de farm a la position : ( " + posX + "  " + posY + ") a echouée pour cause de : " + e.getMessage());*/
            }
        }


        System.out.println();
        System.out.println();
        System.out.println();
        System.out.println("liste de tout les batiments de Player1");
        System.out.println(gManager.getCurrentPlayer().getBuildings());

        
        
        
        for (Building building : gManager.getCurrentPlayer().getBuildings()){
            System.out.println(building.getPosition().getX()+ " " + building.getPosition().getY());
        }

        


    
    }
    
}
