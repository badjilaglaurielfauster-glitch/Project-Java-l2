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
    public Potential produceRessources() {
        return new Potential(ressources, 1);
    }  
    
    
    
}
