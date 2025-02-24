package util;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import util.Direction;
import util.TilesType.*;
import util.CantPutBuildingAtThisPositionException;

public class GameManager {

    protected Player player1;
    protected Player player2;
    protected Player currentPlayer;
    protected Board Board;


    public GameManager(Player player1,Player player2){
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.Board = new Board(10, 10);
    }

    public Player getCurrentPlayer () {

        return this.currentPlayer;
    }

    /*
     * swaps the current player
     */
    public void swapPlayer(){
        if (this.currentPlayer.equals(this.player1)){
            this.currentPlayer = this.player2;
        }
        else {
            this.currentPlayer = this.player1;
        }
    }

    /**
     * provide the Board
     * @return the Board 
     */
    public Board getBoard(){
        return this.Board;
    }


    /**
     * prints out a serie of information regarding the cost of each building
     */
    public void printAllPricesBuilds(){

        System.out.println("Port, cost -> Sheep:2 Wood:1");
        System.out.println("farm, cost -> Ore:1 Wood:1");
        System.out.println("big farm, cost -> Wood:2 Wheat:1 Sheep:1");
        System.out.println("camp, cost -> Ore:3 Wood:2");


    }

    /**
     * sets a building at a wanted position in the board
     * @param building the building
     * @param x abciss
     * @param y ordonee
     * @throws CantPutBuildingAtThisPositionException if the building placement does not follow game rules
     */
    public void setBuildingAtPosition(Building building,int x,int y) throws CantPutBuildingAtThisPositionException{
        
        
        /*if (this.Board.getIslandAtPostion(x, y).getType().equals("SeaTile") ){
            
            if( !building.getType().equals("Port")){
            System.out.println("le batiment ne peut pas etre placé sur un tile sea ");
            throw new CantPutBuildingAtThisPosition("le batiment ne peut pas etre placé sur un tile sea ");
            }
            else {
                boolean Trouve = false;
                for (Direction dir : Direction.values()){
                    try{
                        if(!(this.Board.getIslandAtPostion(x+dir.getDirX(), y+dir.getDirY()).getType().equals("SeaTile"))){
                            this.Board.setBuildingAtPosition(building, dir.getDirX(), dir.getDirY());
                            System.out.println(building.getType() + "has been set on "+ this.Board.getIslandAtPostion(x, y).getType() +"("+x+","+y+")");
                            Trouve = true;
                            break;
                        }
                    }
                    catch (ArrayIndexOutOfBoundsException e){

                    }
                }
                if (!Trouve) {
                    System.out.println("le port n'a pas de tile terrestre a proximité");
                    throw new CantPutBuildingAtThisPosition("le port n'a pas de tile terrestre a proximité");

                    
                }


            }

        }
        else{
            if(!building.getType().equals("Port")){
                this.Board.setBuildingAtPosition(building, x, y);
                System.out.println(building.getType() + "has been set on "+ this.Board.getIslandAtPostion(x, y).getType().substring(0, 1) +"("+x+","+y+")");
            }
            else{
                System.out.println("you cant put terrestrial building on Sea");
                throw new CantPutBuildingAtThisPosition("you cant put terrestrial building on Sea");
            }
            
        }*/




        if(this.Board.getIslandAtPostion(x, y).getBuilding() == null){

        
        if(building.getType().equals("Port")){
            if (this.Board.getIslandAtPostion(x, y).getType().equals("SeaTile")){

                boolean Trouve = false;
                for (Direction dir : Direction.values()){
                    try{
                        if(!(this.Board.getIslandAtPostion(x+dir.getDirX(), y+dir.getDirY()).getType().equals("SeaTile"))){
                            this.Board.setBuildingAtPosition(building, dir.getDirX(), dir.getDirY());
                            System.out.println(building.getType() + "has been set on "+ this.Board.getIslandAtPostion(x, y).getType() +"("+x+","+y+")");
                            Trouve = true;
                            this.currentPlayer.addBuilding(building);
                            building.setPosition(new Position(x, y));
                            break;
                        }
                    }
                    catch (ArrayIndexOutOfBoundsException e){

                    }
                }
                if (!Trouve) {
                    System.out.println("le port n'a pas de tile terrestre a proximité");
                    throw new CantPutBuildingAtThisPositionException("le port n'a pas de tile terrestre a proximité");

                    
                }

            }
            else{
                throw new CantPutBuildingAtThisPositionException("le port se pose sur la mer");
            }
        }
        else{
            if(!this.Board.getIslandAtPostion(x, y).getType().equals("SeaTile")){
                this.Board.setBuildingAtPosition(building, x, y);
                System.out.println(building.getType() + "has been set on "+ this.Board.getIslandAtPostion(x, y).getType().substring(0, 1) +"("+x+","+y+")");
                this.currentPlayer.addBuilding(building);
                building.setPosition(new Position(x, y));
            
            }
            else{
                throw new CantPutBuildingAtThisPositionException("can't put terrestrial building on sea");
            }
        }}
        else{
            throw new CantPutBuildingAtThisPositionException("batiment deja placé ici");
        }
    
        
    }






    


}
