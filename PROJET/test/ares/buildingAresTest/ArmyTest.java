package ares.buildingAresTest;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.WarriorMinimumException;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;
import util.Building;
import util.CantEvolveException;

class ArmyTest {

    private Army army3;
    private Army army2;

    @BeforeEach
    public void setUp() throws WarriorMinimumException {
        army2 = new Army(3);
        army3 = new Army(6);
    }

    @Test
    public void canEvolveTest() {
        assertFalse(army2.canEvolve());
        assertTrue(army3.canEvolve());
    }
    @Test
    public void evolveTest() throws CantEvolveException {
        boolean vrai = false;
        assertThrows(CantEvolveException.class,() ->army2.evolve(false), "Evolve should throw CantEvolveException");
        Building camp = army3.evolve(vrai);
        assertTrue(camp instanceof Camp); 
    }

    @Test
    public void getMultiplierTest() {
        assertEquals(1, army2.getMultiplier());
    }
}
