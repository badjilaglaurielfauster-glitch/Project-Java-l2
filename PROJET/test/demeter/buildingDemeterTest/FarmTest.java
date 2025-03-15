package demeter.buildingDemeterTest;
    
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import util.Building;
import util.CantEvolveException;
import util.CantMakeThisActionException;
import demeter.buildingDemeter.Exploitation;
import demeter.buildingDemeter.Farm;

public class FarmTest {
    private Farm farm;
    
    @BeforeEach
    public void setUp() {
        farm = new Farm(1);
    }
    
    @Test
    public void canEvolveTest() {
        assertTrue(farm.canEvolve());
    }
    
    @Test
    public void evolveTest() throws CantEvolveException {
        boolean vrai = true;
        Building exploitation = farm.evolve(vrai);
        assertTrue(exploitation instanceof Exploitation); 
    }
    
    @Test
    public void getMultiplierTest() {
        assertEquals(1, farm.getMultiplier());
    }
    
    @Test
    public void addWarriorThrowsExceptionTest() throws UnsupportedOperationException{
        assertThrows(UnsupportedOperationException.class, () -> farm.addWarrior(5), "addWarrior should throw UnsupportedOperationException");
    }
    
}

