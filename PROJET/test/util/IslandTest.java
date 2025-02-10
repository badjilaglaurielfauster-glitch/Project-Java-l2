package util;

import util.TilesType.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;

public class IslandTest {
    
    private Island island;
    private ForestTile forest;

    @BeforeEach
    void setUp() {
        forest = new ForestTile();
        island = new Island(forest);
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

    // Uncomment and complete these tests when the Building-related methods are implemented
//    @Test
//    void testGetBuilding() {
//        assertNull(island.getBuilding());
//    }

//    @Test
//    void testSetBuilding() {
//        Building mockBuilding = mock(Building.class);
//        island.setBuilding(mockBuilding);
//        assertEquals(mockBuilding, island.getBuilding());
//    }
}

