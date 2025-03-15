package ares.buildingAresTest;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ares.buildingAres.Camp;
import util.Building;
import util.CantEvolveException;

public class CampTest {

        private Camp camp;
    
        @BeforeEach
        public void setUp() {
            camp = new Camp(10);
        }
    
        @Test
        public void canEvolveTest() {
            assertFalse(camp.canEvolve());
        }
    
        @Test
        public void addWarriorTest() {
            camp.addWarrior(5);
            assertEquals(15, camp.getDimension());
        }
    
        @Test
        public void evolveThrowsExceptionTest() throws CantEvolveException {
            assertThrows(CantEvolveException.class, () -> camp.evolve(false), "Evolve should throw CantEvolveException");
        }
    
        @Test
        public void getMultiplierTest() {
            assertEquals(2, camp.getMultiplier());
        }
    }