package util;

public enum Tiles {

    SEA("_"), MOUTAIN ("M"), FOREST("O"), FIELD("F"), PASTURE("P");

    private String tiles;

    /**
    *Tiles constructor with the tiles.
    * @param tiles the tiles.
    */
    Tiles(String tiles){
        this.tiles = tiles; 
    }
        
    /**
    * Get the tiles of the constructor.
    * @return the tiles of the constuctor.
    */
    public String getTiles(){
       return this.tiles ;
    } 
}