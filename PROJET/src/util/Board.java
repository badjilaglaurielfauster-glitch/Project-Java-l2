package util;


import util.TilesType.*;
import java.util.*;


public class Board {

    private static final int MIN_SIZE = 10;
    private static final int MAX_SIZE = 20;
    private Island[][] grid;
    private int rows;
    private int columns;
    private Random alea;




    /**
     * provide a board object  between max and min size. the board does not have to be a square.
     * @param rows the number of rows
     * @param columns the number of columns
     */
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



    /** Fill the board following the rules , meaning that after the call the board this board has 2/3 of sea and the board has   only terrestrial tiles that are connected to another terrestrial tile*/
public void trucBoard() {
    int totalTiles = rows * columns;
    int seaTilesNeeded = (2 * totalTiles) / 3;
    int seaTilesPlaced = 0;
    
    while (seaTilesPlaced < seaTilesNeeded) {
        int y = this.alea.nextInt(this.columns);
        int x = this.alea.nextInt(this.rows);
        if (this.grid[x][y] == null){
            this.grid[x][y] = new Island(new SeaTile());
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
 * @param x the line value
 * @param y the column value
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

    /**
     * provie the number of rows
     * @return the nunmber of rows
     */
    public int getRows(){
        return this.rows;
    }



    /**
     * provide the number of columns
     * @return the number of columns
     */
    public int getColumns(){
        return this.columns;
    }



    /**check if the the indices are in the board
     * @param x the line value  
     * @param y the column value
     * @return true if the indices respect the limits of this board
     */
    public boolean isValidPosition(int x,int y){
        return x >= 0 && x < this.rows && y>=0 && y < this.columns;
    }



    /**Display the board
     *@param affichePosOnGrid parameter that is set to true if you want to display the absciss and ordonee 
     */
    public void display(boolean affichePosOnGrid){
        for(int i=0;i<this.grid.length;i++){
            for (int j=0;j<this.grid[i].length;j++){

               

               if (this.grid[i][j] != null){
                 
                if(this.grid[i][j].getType().equals("SeaTile")){
                    System.out.print(" [ - - - -");
                    
                }
                else
                {
                    System.out.print(" [ 0 0 0 ");

                    if(this.grid[i][j].getType().equals("PastureTile")){
                        System.out.print("P");
                    }
                    else if(this.grid[i][j].getType().equals("MountainTile")){
                        System.out.print("M");
                    }
                    else if(this.grid[i][j].getType().equals("ForestTile")){
                        System.out.print("O");
                    }
                    else if(this.grid[i][j].getType().equals("FieldTile")){
                        System.out.print("F");
                    }


                }
               
               
                }
                if( affichePosOnGrid){
                    System.out.print(" " + i + " " + j);
                }
                System.out.print(" ] ");
               } 
               System.out.println();

               

            }
            
        
        System.out.println();
                
}      



    /**place the building to this position
     * @param building the building to placed
     * @param x the coordinate x
     * @param y the coordinate y
     */
    public void setBuildingAtPosition(Building building,int x,int y){
        this.grid[x][y].setBuilding(building);
        this.grid[x][y].getBuilding().setPosition(new Position(x,y)); 


    }



    /**return the island at this position
     * @param x the coordinates x
     * @param y the coordinates y
     * @return the isalnd at this position
     */
    public Island getIslandAtPostion(int x,int y){
        return this.grid[x][y];
    }


    /**return the Building at this position
     * @param pos the position given
     * @return the building at this position
     */
    public Building getBuildingAtPosition(Position pos){
        Island ile = this.getIsland(pos);

        if(ile != null){
            return ile.getBuilding();
        }
        return null;
    }


    /**
     * returns the list of positions of grid that contains either none or a terrestrial tile 
     * 
     * 
     * @return the list of valid position
     * */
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


    /**
     * this method is used to test if the grid has 2/3 of sea tiles
     * @return true if the board has 2/3 of sea tiles
     */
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


    /**
     * this method is used to test if the grid validate the game rule of  adjacent terrestrial tile
     * @return true if the grid has only terrestrial tiles connected to another terrestrial tile
     */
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


/**return the island at this position
 * @param pos the position
 * @return the island at this island
 */
public Island getIsland(Position pos){
    return this.grid[pos.getX()][pos.getY()];
}

/**manage the yield of all the islands in the board
 * @param p the player who recolts
 */
public void displayYield(Player p){

    for(int i=0;i<this.rows;i++){
        for(int j=0;j<this.columns;j++){
            if(this.grid[i][j].getBuilding() != null){
                Yield res = this.grid[i][j].produceRessource();
                System.out.println("Tile(" + i + "," + j +") produces " + res.getQuantity() +" "+ res.getRessources());
                p.addRessource(res.getRessources(), res.getQuantity());
            }

        }
    }
}




    
}