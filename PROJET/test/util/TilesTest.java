package util;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class TilesTest {

    private Tiles tiles1;
    private Tiles tiles2;
    private Tiles tiles3;
    private Tiles tiles4;
    private Tiles tiles5;

    @BeforeEach
    public void setUp() {
        tiles1 = Tiles.SEA;
        tiles2 = Tiles.FIELD;
        tiles3 = Tiles.MOUTAIN;
        tiles4 = Tiles.FOREST;
        tiles5 = Tiles.PASTURE;
    }

    @Test
    public void getTilesTest(){
        assertEquals("_",tiles1.getTiles());
        assertEquals("F",tiles2.getTiles());
        assertEquals("M",tiles3.getTiles());
        assertEquals("O",tiles4.getTiles());
        assertEquals("P",tiles5.getTiles());
    }

}