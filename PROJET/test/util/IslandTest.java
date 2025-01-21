package util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;

public class IslandTest {
    
    private Island island;

    @BeforeEach
    void setUp() {
        island = new Island("FOREST");
    }

    @Test
    void getTypeTest() {
        assertEquals("Forest", island.getType());
    }

    @Test
    void getRessourcesTest() {
        assertEquals("WOOD", island.getRessources());
    }

    @Test
    void produceRessourceTest() {
        // Mock the resource produced by the tile
        Yield mockYield = mock(Yield.class);

        // Verify the resource produced by the island
        assertEquals(mockYield, island.produceRessource());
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

