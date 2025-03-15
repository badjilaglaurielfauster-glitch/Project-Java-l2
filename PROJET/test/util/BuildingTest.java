package util;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.*;
import ares.buildingAres.*;
import demeter.buildingDemeter.*;

public class BuildingTest {
    private Building b1;
    private Building b2;
    private PlayerAres p1;
    private Position pos1;
    private Position pos2;


    @BeforeEach
    public void Initialize() throws WarriorMinimumException {
        b1 = new Army(3);
        b2 = new Farm(2);
        p1 = new PlayerAres("Jacques",9);
        pos1 = new Position(3, 4);
        pos2 = new Position(5, 3);
        p1.addBuilding(b1);
        b1.setOwner(p1);
        b1.setPosition(pos1);
        b2.setPosition(pos2);
    }

    @Test
    public void Getters(){
        assertFalse(b1.canEvolve());
        assertTrue(b2.canEvolve());
        assertEquals(pos1, b1.getPosition());
        assertEquals(pos2, b2.getPosition());
        assertEquals(p1, b1.getOwner());
        assertEquals(3, b1.getDimension());
        assertEquals(2, b2.getDimension());
        assertEquals(1, b1.getMultiplier());

    }

    @Test
    public void WorkWell() throws CantEvolveException{
        boolean faux = false;
        p1.addWarriorToBuilding(pos1,2);
        assertEquals(7, p1.getWarrior());
        assertEquals(5, b1.getDimension());
        assertTrue(b1.canEvolve());
        Building b3 = b1.evolve(faux);

        assertNotNull(b3);
        assertEquals(Camp.class, b3.getClass());
        assertEquals(5, b3.getDimension());
    }
    
}
