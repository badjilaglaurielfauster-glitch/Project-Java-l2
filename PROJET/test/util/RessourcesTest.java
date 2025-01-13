package util;

import java.util.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class RessourcesTest {

    private Ressources ressources1;
    private Ressources ressources2;
    private Ressources ressources3;
    private Ressources ressources4;

    @BeforeEach
    public void setUp() {
        ressources1 = Ressources.WOOD;
        ressources2 = Ressources.SHEEP;
        ressources3 = Ressources.WHEAT;
        ressources4 = Ressources.ORE;
    }

    @Test
    public void getRessourcesTest(){
        assertEquals("WOOD",ressources1.getRessources());
        assertEquals("SHEEP",ressources2.getRessources());
        assertEquals("WHEAT",ressources3.getRessources());
        assertEquals("ORE",ressources4.getRessources());
    }

    
}
