package util.TilesType;

import util.*;

public class ForestTile extends Tiles{

    /**create a Forest's Tile */
    public ForestTile(){
        super(Ressources.WOOD);
    }


    
    /**return a new Ressource produced by the Tile
     * @return a new Ressource produced by the Tile
     */
    @Override
    public Potential produceRessources() {
        return new Potential(ressources, 1);
       
    }

    
    
}
