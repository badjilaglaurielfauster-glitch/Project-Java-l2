package util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;

public class PositionTest {

    private Position position1;
    private Position position2;

    @BeforeEach
    public void setUp() {
        position1 = new Position(10, 20);
        position2 = new Position(-5, 15);
    }

    @Test
    public void getXTest() {
        assertEquals(10, position1.getX());
        assertEquals(-5, position2.getX());
    }

    @Test
    public void getYTest() {
        assertEquals(20, position1.getY());
        assertEquals(15, position2.getY());
    }
    
}
