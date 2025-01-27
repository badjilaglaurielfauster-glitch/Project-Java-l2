package util.TilesType;

import util.*;

public class FieldTile extends Tiles {

    /**create a Field's Tile */
    public FieldTile(){
        super(Ressources.WHEAT);
    }


    
    /**return a new Ressource produced by the Tile
     * @return a new Ressource produced by the Tile
     */
    @Override
    public Yield produceRessources() {
        return new Yield(ressources, 1);
        
    }
    
}
