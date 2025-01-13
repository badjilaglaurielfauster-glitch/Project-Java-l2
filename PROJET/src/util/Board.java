package util;


import java.util.*;
import java.util.Random;


public class Board {

    private static final int MIN_SIZE = 7;
    private static final int MAX_SIZE = 12;
    private Tiles[][] grid;
    private int rows;
    private int columns;
    private Random alea;

    public Board(int rows,int columns){
        if (rows < MIN_SIZE || rows > MAX_SIZE || columns < MIN_SIZE || columns > MAX_SIZE) {
            throw new IllegalArgumentException("The dimensions have to be between " 
                + MIN_SIZE + " and " + MAX_SIZE);
        }
        this.rows = rows;
        this.columns = columns;
        this.grid = new Tiles[rows][columns];
        this.alea = new Random();
    }



    /** Fill the board following the rules */
public void trucBoard() {
    int totalTiles = rows * columns;
    int seaTilesNeeded = (2 * totalTiles) / 3;
    int seaTilesPlaced = 0;
    
    while (seaTilesNeeded>=seaTilesPlaced) {
        int y = this.alea.nextInt(this.columns);
        int x = this.alea.nextInt(this.rows);
        if (this.grid[y][x] == null){
            this.grid[y][x] = Tiles.SEA;
            seaTilesPlaced++;
        }

    }

    for (int i =0;i<this.rows;i++){
        for (int j = 0;j<this.columns;j++){
            
            boolean trouve = false;
            Direction directions = Direction.values();
            int elem = 0;
            while (!trouve && elem<4)
                
                
                try {
                    if (this.grid[directions[elem].getDirX()][directions[elem].getDirY()] != ){


                    }

                }
                catch(IndexOutOfBoundsException e){           
                }
                
            
        }
    }

}

/** Check if a tile respects adjacency rules
 * @param x
 * @param y
 * @return true if a tuile non sea can be placed here
 */
public boolean isValidTile(int x, int y) {
    for (Direction dir : Direction.values()) {
        int newX = x + dir.getDirX();
        int newY = y + dir.getDirY();

        if (isValidPosition(newX, newY) && grid[newX][newY] != Tiles.SEA) {
            return true; 
        }
    }
    return false; 
}



/**return a Tiles except a sea tile*/
public Tiles getTiles(){
    Tiles[] tiles = {Tiles.FIELD, Tiles.FOREST, Tiles.MOUTAIN, Tiles.PASTURE};
    return tiles[alea.nextInt(tiles.length)];
}




    /**check if the the indices are in the board
     * @param x 
     * @param y
     * @return true if the indices respect the limits of this board
     */
    public boolean isValidPosition(int x,int y){
        return x >= 0 && x < this.rows && y>=0 && y < this.columns;
    }



    /**Display the board */
    public void display(){
        for(int i=0;i<this.grid.length;i++){
            for (int j=0;j<this.grid[i].length;j++){
                if(this.grid[i][j] == Tiles.SEA){
                    System.out.print(Tiles.SEA.getTiles());
                }
                else if(this.grid[i][j] == Tiles.PASTURE){
                    System.out.print(Tiles.PASTURE.getTiles());
                }
                else if (this.grid[i][j] == Tiles.MOUTAIN){
                    System.out.print(Tiles.MOUTAIN.getTiles());
                }
                else if(this.grid[i][j] == Tiles.FOREST){
                    System.out.print(Tiles.FOREST.getTiles());
                }
                else if(this.grid[i][j] == Tiles.FIELD){
                    System.out.print(Tiles.FIELD.getTiles());
                }
                else {
                    System.out.print("N");
                }

            }
            System.out.println();
        }
        System.out.println();
    }

    
}
