package util;

import util.TilesType.*;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;

import ares.buildingAres.Camp;

public class IslandTest {
    
    private Island island;
    private ForestTile forest;
    private Position pos;

    @BeforeEach
    void setUp() {
        forest = new ForestTile();
        island = new Island(forest, pos);
    }

    @Test
    void getTypeTest() {
        assertEquals("ForestTile", island.getType());
    }

    @Test
    void getRessourcesTest() {
        assertEquals(Ressources.WOOD, island.getRessources());
    }

    @Test
    void produceRessourceTest() {
        assertEquals(1, island.produceRessource().getQuantity());
        assertEquals(Ressources.WOOD, island.getRessources());
        
       
    }

    
    @Test
    void testGetBuilding() {
        assertNull(island.getBuilding());
    }

    @Test
    void testSetBuilding() {
        Camp camp = new Camp(4);
        island.setBuilding(camp);
        assertEquals(camp, island.getBuilding());
    }

   
}

