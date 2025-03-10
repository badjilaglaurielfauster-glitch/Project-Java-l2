package util.TilesType;

import util.*;

public class MountainTile extends Tiles{

    /**create a Mountain's Tile */
    public MountainTile(){
        super(Ressources.ORE);
    }




    /**return a new Ressource produced by the Tile
     * @return a new Ressource produced by the Tile
     */
    @Override
    public Yield produceRessources() {
        return new Yield(ressources, 1);
    }


    
}
