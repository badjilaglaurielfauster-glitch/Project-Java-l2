package util;

import java.util.*;

public class GameMain {

    public static void main(String[] args) {

        Board grid = new Board(7, 7);
        grid.trucBoard();
        grid.display();
        boolean rules1 = grid.validateBoard();
        boolean rules2 = grid.validateProximityRule();
        System.out.println("the rules one is " + rules1);
        System.out.println("the rules 2 is " + rules2);

        List<Position> res = grid.getPositions();

        System.out.println("valid positions : ");

        for(Position ress : res){
            System.out.println("( " + ress.getX() + "," + ress.getY() +")");
        }


    
    }
    
}
