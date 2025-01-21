package util;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class YieldTest {

    private Yield yieldWood;
    private Yield yieldSheep;

    @BeforeEach
    public void setUp() {
        yieldWood = new Yield(Ressources.WOOD, 10);
        yieldSheep = new Yield(Ressources.SHEEP, 5);
    }
    

    @Test
    public void addQuantityTest() {
        yieldWood.addQuantity(5);
        assertEquals(15, yieldWood.getQuantity());

        yieldSheep.addQuantity(3);
        assertEquals(8, yieldSheep.getQuantity());
    }

    @Test
    public void subQuantityTest() {
        // Test de la soustraction de quantité
        yieldWood.subQuantity(3);
        assertEquals(7, yieldWood.getQuantity());

        yieldSheep.subQuantity(2);
        assertEquals(3, yieldSheep.getQuantity());
    }

    @Test
    public void getRessourcesTest() {
        // Test pour obtenir le type de ressource
        assertEquals(Ressources.WOOD, yieldWood.getRessources());
        assertEquals(Ressources.SHEEP, yieldSheep.getRessources());
    }

    @Test
    public void getQuantityTest() {
        assertEquals(10, yieldWood.getQuantity());
        assertEquals(5, yieldSheep.getQuantity());
    }
    
}
