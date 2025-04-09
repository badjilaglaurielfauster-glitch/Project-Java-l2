package demeter;

import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import demeter.PlayerDemeter;
import demeter.buildingDemeter.Farm;
import util.*;

public class PlayerDemeterTest {
    private PlayerDemeter player1;
    private PlayerDemeter player2;


    @BeforeEach
    public void before(){
        this.player1 = new PlayerDemeter("Pride");
        this.player2 = new PlayerDemeter("Doppelganger");
    }


    @Test
    public void testGetName() {
        assertEquals("Pride", player1.getName());
        assertEquals("Doppelganger", player2.getName());
    }


    @Test
    public void testGetRessources() {
        assertEquals(0, player1.getNumberOfRessources(Ressources.WHEAT));
        assertEquals(0, player1.getNumberOfRessources(Ressources.ORE));
        assertEquals(0, player1.getNumberOfRessources(Ressources.SHEEP));
        assertEquals(0, player1.getNumberOfRessources(Ressources.WOOD));
    }


    @Test
    public void testAddRessource() {
        player1.addRessource(Ressources.WHEAT, 5);
        player1.addRessource(Ressources.ORE, 3);
        player1.addRessource(Ressources.SHEEP, 2);
        player1.addRessource(Ressources.WOOD, 1);

        assertEquals(5, player1.getNumberOfRessources(Ressources.WHEAT));
        assertEquals(3, player1.getNumberOfRessources(Ressources.ORE));
        assertEquals(2, player1.getNumberOfRessources(Ressources.SHEEP));
        assertEquals(1, player1.getNumberOfRessources(Ressources.WOOD));


    }

    @Test
    public void testGetBuildings() {
        assertEquals(0, player1.getBuildings().size());
        assertEquals(0, player2.getBuildings().size());
    }

    @Test
    public void testAddBuilding() {
        Farm building1 = new Farm( 1);
        Farm building2 = new Farm( 1);

        player1.addBuilding(building1);
        player2.addBuilding(building2);

        assertEquals(1, player1.getBuildings().size());
        assertEquals(1, player2.getBuildings().size());
        assertEquals(building1, player1.getBuildings().get(0));
        assertEquals(building2, player2.getBuildings().get(0));
    }


    @Test
    public void testRemoveBuilding() {
        Farm building1 = new Farm( 1);
        Farm building2 = new Farm( 1);
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(1, 1);
        building1.setPosition(pos1);
        building2.setPosition(pos2);
        building1.setOwner(player1);
        building2.setOwner(player2);

        player1.addBuilding(building1);
        player2.addBuilding(building2);

        player1.removeBuilding(building1);
        player2.removeBuilding(building2);

        assertEquals(0, player1.getBuildings().size());
        assertEquals(0, player2.getBuildings().size());
    }


    @Test
    public void nbRobber(){
        assertEquals(0, player1.getNbRobber());
        assertEquals(0, player2.getNbRobber());

        player1.addRobber();
        player1.addRobber();

        assertEquals(2, player1.getNbRobber());
        assertEquals(0, player2.getNbRobber());

    }

    @Test
    public void TestRecolte(){
        player1.addRessource(Ressources.WHEAT, 10);
        player1.addRessource(Ressources.ORE, 10);
        player1.addRessource(Ressources.SHEEP, 10);
        player1.addRessource(Ressources.WOOD, 10);

        player1.addBuilding(new Farm(1));

        Map<Ressources, Integer> res = new HashMap<>();
        res.put(Ressources.WHEAT, 1);
        res.put(Ressources.ORE, 1);
        res.put(Ressources.SHEEP, 1);
        


        assertTrue(player1.hasEnoughMoney(res));
        player1.spendRessources(res);
        assertEquals(9, player1.getNumberOfRessources(Ressources.WHEAT));
        assertEquals(9, player1.getNumberOfRessources(Ressources.ORE));
        assertEquals(9, player1.getNumberOfRessources(Ressources.SHEEP));

        assertFalse(player2.hasEnoughMoney(res));





    }

      


}
