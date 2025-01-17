package util;


import util.TilesType.*;
import java.util.*;


public class Board {

    private static final int MIN_SIZE = 7;
    private static final int MAX_SIZE = 12;
    private Island[][] grid;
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
        this.grid = new Island[rows][columns];
        this.alea = new Random();
    }



    /** Fill the board following the rules */
public void trucBoard() {
    int totalTiles = rows * columns;
    int seaTilesNeeded = (2 * totalTiles) / 3;
    int seaTilesPlaced = 0;
    
    while (seaTilesPlaced < seaTilesNeeded) {
        int y = this.alea.nextInt(this.columns);
        int x = this.alea.nextInt(this.rows);
        if (this.grid[y][x] == null){
            this.grid[y][x] = new Island(new SeaTile());
            seaTilesPlaced++;
        }

    }
    //this.display();

    for (int i =0;i<this.rows;i++){
        for (int j = 0;j<this.columns;j++){
            if (this.grid[i][j] == null || ! this.grid[i][j].getType().equals("SeaTile" ) ){

            
            if (isValidTile(i, j)){
                Tiles res = TilesFactory.getRandomTerrestrialTile();
                this.grid[i][j] = new Island(res);
            }
            else{
                this.grid[i][j] = new Island(new SeaTile());
            }
            
            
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

        if (this.isValidPosition(newX, newY) 
        && (grid[newX][newY] == null || ! grid[newX][newY].getType().equals("SeaTile")) 
        ) { 
        return true; 
    }
    
}
     return false;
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
               if (this.grid[i][j] != null){
                 
                if(this.grid[i][j].getType().equals("SeaTile")){
                    System.out.print("_ ");
                }
                else if(this.grid[i][j].getType().equals("PastureTile")){
                    System.out.print("P ");
                }
                else if(this.grid[i][j].getType().equals("MountainTile")){
                    System.out.print("M ");
                }
                else if(this.grid[i][j].getType().equals("ForestTile")){
                    System.out.print("O ");
                }
                else if(this.grid[i][j].getType().equals("FieldTile")){
                    System.out.print("F ");
                }
               
                }
               } 
               System.out.println();

            }
            
        
        System.out.println();
    
}



    /**return the list of Island where the player can to make these actions */
    public List<Position> getPositions(){
        List<Position> res = new ArrayList<>();
        for (int i=0;i<this.grid.length;i++){
            for(int j=0;j<this.grid[i].length;j++){
                if ( ! this.grid[i][j].getType().equals("SeaTile")){
                    res.add(new Position(i, j));
                }
            }
        }
        return res;

    }



    public boolean validateBoard() {
        int seaCount = 0;
    
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                Island tile = grid[i][j];
                if (tile != null && tile.getType().equals("SeaTile")) {
                    seaCount++;
                } else if (!isValidTile(i, j)) {
                    return false; 
                }
            }
        }
    
        System.out.println(seaCount);
        return seaCount >= (2 * rows * columns) / 3;
    }



    public boolean validateProximityRule() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                Island tile = grid[i][j];
    
                
                if (tile != null && ! tile.getType().equals("SeaTile")) {
                    boolean hasNonSeaNeighbor = false;
    
                    
                    for (Direction dir : Direction.values()) {
                        int neighborX = i + dir.getDirX();
                        int neighborY = j + dir.getDirY();
    
                        if (isValidPosition(neighborX, neighborY)) {
                            Island neighbor = grid[neighborX][neighborY];
    
                            
                            if (neighbor != null && ! neighbor.getType().equals("SeaTile") ) {
                                hasNonSeaNeighbor = true;
                                break;
                            }
                        }
                    }
    
                    
                    if (!hasNonSeaNeighbor) {
                        System.out.println("Tuile terrestre sans voisin non-SEA : (" + i + ", " + j + ")");
                        return false;
                    }
                }
            }
        }
        
        return true;
    }

    
//faites pas attention aux deux dernieres methodes c'est juste pour verifier que le tableau respecte les regles


    
}