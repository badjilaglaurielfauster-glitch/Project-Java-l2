package util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.beans.Transient;

import org.junit.jupiter.api.Test;

public class DirectionTest {

    @Test
    public void directionirectionValuesTest() {
        // Test for each direction's dx and dy values
        // Test E (East)
        assertEquals(1, Direction.E.getDirX());
        assertEquals(0, Direction.E.getDirY());

        // Test N (North)
        assertEquals(0, Direction.N.getDirX());
        assertEquals(-1, Direction.N.getDirY());

        // Test W import java.util.ArrayList;
        assertEquals(-1, Direction.W.getDirX());
        assertEquals(0, Direction.W.getDirY());

        // Test S (South)
        assertEquals(0, Direction.S.getDirX());
        assertEquals(1, Direction.S.getDirY());
    }
}
