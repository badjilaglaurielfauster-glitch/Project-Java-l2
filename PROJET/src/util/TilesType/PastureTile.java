package util.TilesType;

import util.*;

public class PastureTile extends Tiles{

    /**create a Pasture Tile */
    public PastureTile(){
        super(Ressources.SHEEP);

    }

    /**return a new Ressource produced by the Tile
     * @return a new Ressource produced by the Tile
     */
    @Override
    public Yield produceRessources() {
        return new Yield(ressources, 1);
    }  
    
    
    
}
