package util.TilesType;

import util.*;
import java.util.*;

public class TilesFactory {

    /**
     * Provide a random terrestrial tile with an instance of the tile type.
     * @return the terrestrial tile
     */
    public static Tiles getRandomTerrestrialTile(){
        Random alea = new Random();
        List<Tiles> tiles = new ArrayList<>();
        tiles.add(new FieldTile());
        tiles.add(new PastureTile());
        tiles.add(new MountainTile());
        tiles.add(new ForestTile());

        int index = alea.nextInt(tiles.size());

        return tiles.get(index);



    }
    
}
