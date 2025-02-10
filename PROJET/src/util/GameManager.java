package util;

import java.util.List;

public class GameManager {

    protected Player player1;
    protected Player player2;
    protected Board Board;


    public GameManager(Player player1,Player player2){
        this.player1 = player1;
        this.player2 = player2;
        this.Board = new Board(10, 10);
    }


    public Board getBoard(){
        return this.Board;
    }



    public void printAllPricesBuilds(){

        System.out.println("Port, cost -> Sheep:2 Wood:1");
        System.out.println("farm, cost -> Ore:1 Wood:1");
        System.out.println("big farm, cost -> Wood:2 Wheat:1 Sheep:1");
        System.out.println("camp, cost -> Ore:3 Wood:2");


    }


    public void setBuildingAtPosition(Building building,int x,int y){
        this.Board.setBuildingAtPosition(building, x, y);
        System.out.println(building.getType() + "has been set on "+ this.Board.getIslandAtPostion(x, y).getType().substring(0, 1) +"("+x+","+y+")");
    }






    


}
