package util;

import java.util.*;

public enum Tiles {

    SEA("_"), MOUTAIN ("M"), FOREST("O"), FIELD("F"), PASTURE("P");

    private String tiles;

    /**
    *Tiles constructor with the tiles.
    * @param tiles the tiles.
    */
    private Tiles(String tiles){
        this.tiles = tiles; 
    }
        
    /**
    * Get the tiles of the constructor.
    * @return the tiles of the constuctor.
    */
    public String getTiles(){
       return this.tiles ;
    }
    

    /**
     * provide a random terrestrial tile
     * @return the terrestrial tile
     */
    public static Tiles getRandomTerrestrialTile(){
        Random random = new Random();
        ArrayList<Tiles> tilesList = new ArrayList<>();
        tilesList.add(FIELD);
        tilesList.add(PASTURE);
        tilesList.add(MOUTAIN);
        tilesList.add(FOREST);

        int index = random.nextInt(4);

        return tilesList.get(index);

    }
}