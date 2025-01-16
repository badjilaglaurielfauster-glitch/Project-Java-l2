package util;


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
    
    while (seaTilesNeeded>=seaTilesPlaced) {
        int y = this.alea.nextInt(this.columns);
        int x = this.alea.nextInt(this.rows);
        if (this.grid[y][x] == null){
            this.grid[y][x] = new Island(Tiles.SEA);
            seaTilesPlaced++;
        }

    }
    //this.display();

    for (int i =0;i<this.rows;i++){
        for (int j = 0;j<this.columns;j++){
            if (this.grid[i][j] == null || this.grid[i][j].getType() != Tiles.SEA ){

            
            if (isValidTile(i, j)){
                Tiles res = Tiles.getRandomTerrestrialTile();
                Ressources ress = Island.getResourceForTile(res);
                this.grid[i][j] = new Island(res,ress);
            }
            else{
                this.grid[i][j] = new Island(Tiles.SEA);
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
        && (grid[newX][newY] == null || grid[newX][newY].getType() != Tiles.SEA) 
        ) { 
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
               if (this.grid[i][j] != null){
                switch ( (this.grid[i][j].getType())) {
                    case SEA:
                        System.out.print("_ ");
                        break;
                    case FOREST:
                        System.out.print("O ");
                        break;
                    case MOUTAIN:
                        System.out.print("M ");
                        break;
                    case FIELD:
                         System.out.print("F ");
                        break;
                    case PASTURE:
                        System.out.print("P ");
                        break;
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
                if (this.grid[i][j].getType() != Tiles.SEA){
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
                if (tile != null && tile.getType() == Tiles.SEA) {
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
    
                
                if (tile != null && tile.getType() != Tiles.SEA) {
                    boolean hasNonSeaNeighbor = false;
    
                    
                    for (Direction dir : Direction.values()) {
                        int neighborX = i + dir.getDirX();
                        int neighborY = j + dir.getDirY();
    
                        if (isValidPosition(neighborX, neighborY)) {
                            Island neighbor = grid[neighborX][neighborY];
    
                            
                            if (neighbor != null && neighbor.getType() != Tiles.SEA) {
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