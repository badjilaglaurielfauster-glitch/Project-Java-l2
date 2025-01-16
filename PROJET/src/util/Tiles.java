package util;

import java.util.*;

public enum Tiles {

    SEA,
     MOUTAIN,
      FOREST,
       FIELD,
        PASTURE;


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