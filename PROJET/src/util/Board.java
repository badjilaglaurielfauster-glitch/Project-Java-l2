package util;


import util.TilesType.*;
import java.util.*;
import util.*;
import ares.*;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;
import demeter.*;
import demeter.buildingDemeter.Exploitation;
import demeter.buildingDemeter.Farm;


public class Board {

    private static final int MIN_SIZE = 10;
    private static final int MAX_SIZE = 20;
    private Island[][] grid;
    private int rows;
    private int columns;
    private Random alea;
    public static final String ANSI_RESET = "\u001B[0m";
    public static final String ANSI_BLACK = "\u001B[30m";
    public static final String ANSI_RED = "\u001B[31m";
    public static final String ANSI_GREEN = "\u001B[32m";
    public static final String ANSI_YELLOW = "\u001B[33m";
    public static final String ANSI_BLUE = "\u001B[34m";
    public static final String ANSI_PURPLE = "\u001B[35m";
    public static final String ANSI_CYAN = "\u001B[36m";
    public static final String ANSI_WHITE = "\u001B[37m";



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
            this.grid[x][y] = new Island(new SeaTile(),new Position(x, y));
            seaTilesPlaced++;
        }

    }
    //this.display();

    for (int i =0;i<this.rows;i++){
        for (int j = 0;j<this.columns;j++){
            if (this.grid[i][j] == null || ! this.grid[i][j].getType().equals("SeaTile" ) ){

            
            if (isValidTile(i, j)){
                Tiles res = TilesFactory.getRandomTerrestrialTile();
                this.grid[i][j] = new Island(res,new Position(i, j));
            }
            else{
                this.grid[i][j] = new Island(new SeaTile(),new Position(i, j));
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
     *@param gManager the game manager used to set color and  buildings on Board
     */
    public void display(boolean affichePosOnGrid,GameManager gManager){
        for(int i=0;i<this.grid.length;i++){
            for (int j=0;j<this.grid[i].length;j++){
                String color = ANSI_WHITE;
                if(this.grid[i][j].getBuilding() != null){
                    Building b = this.grid[i][j].getBuilding();
                    if(this.grid[i][j].getBuilding().getOwner().equals(gManager.getPlayer1())){
                        color = ANSI_GREEN;
                        System.out.print(color + "[ "+gManager.getPlayer2().getName().charAt(0)+" "+ ANSI_RESET );
                    }

                    else if(this.grid[i][j].getBuilding().getOwner().equals(gManager.getPlayer2())) {
                        color = ANSI_RED;
                        System.out.print(color + "[ "+gManager.getPlayer2().getName().charAt(0)+ " " + ANSI_RESET );
                    }

                    if(b instanceof Army){
                        System.out.print(color + "A " +  "0" + ((Army)b).getWarriorNumber() + " " + ANSI_RESET );
                    }
                    else if(b instanceof Camp){
                        System.out.print(color + "C " + ((((Camp)b).getWarriorNumber()>=10) ? ((Camp)b).getWarriorNumber(): "0" +  ((Camp)b).getWarriorNumber()) + " " + ANSI_RESET);
                    }
                    else if(b instanceof Farm){
                        System.out.print(color + "F " + "00 " + ANSI_RESET);
                    }
                    else if(b instanceof Exploitation){
                        System.out.print(color + "E " +"00 "+ ANSI_RESET);
                    }
                    else if (b instanceof Port){
                        System.out.print(color + "PORT " + ANSI_RESET);
                    }

                    
                                
                }
                
                else {
                    if(this.grid[i][j].getType().equals("SeaTile")) {
                        color = ANSI_BLUE;
                    }
                    else{
                        color = ANSI_WHITE;
                        System.out.print(color + "[ 0 0 00 " + ANSI_RESET);
                    }
                }
                
               
               
               

               if (this.grid[i][j] != null){
                 
                if(this.grid[i][j].getType().equals("SeaTile")){
                    System.out.print(color + "[ - - -- -" + ANSI_RESET );
                    
                }
                else
                {
                    

                    if(this.grid[i][j].getType().equals("PastureTile")){
                        System.out.print(color +"P" + ANSI_RESET);
                    }
                    else if(this.grid[i][j].getType().equals("MountainTile")){
                        System.out.print(color +"M" + ANSI_RESET);
                    }
                    else if(this.grid[i][j].getType().equals("ForestTile")){
                        System.out.print(color +"O" + ANSI_RESET);
                    }
                    else if(this.grid[i][j].getType().equals("FieldTile")){
                        System.out.print(color +"F" + ANSI_RESET);
                    }


                }
               
               
                }
                if( affichePosOnGrid){
                    System.out.print(color +" " + i + " " + j + ANSI_RESET);
                }
                System.out.print(color +" ] " + ANSI_RESET);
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
                if ( ! this.grid[i][j].getType().equals("SeaTile") && this.grid[i][j].getBuilding() == null){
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
           Island ile = this.grid[i][j];
           Building b = ile.getBuilding();
           if(b != null && b.getOwner().equals(p)){
            Yield y = ile.produceRessource();
            p.addRessource(y.getRessources(), y.getQuantity());
            System.out.println("Tile(" + i + "," + j + ") produit " + y.getQuantity() + " " + y.getRessources());

           }
          

        }
    }
}




    
}