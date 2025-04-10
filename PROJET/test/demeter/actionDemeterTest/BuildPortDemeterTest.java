package demeter.actionDemeterTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;


import demeter.PlayerDemeter;
import demeter.actionDemeter.BuildPortDemeter;
import demeter.buildingDemeter.PortDemeter;
import util.*;
import util.listChooser.*;

public class BuildPortDemeterTest {
    private GameManager gameManager;
    private ListChooser list;
    private BuildPortDemeter action;


    @BeforeEach
    public void setUp() {
        gameManager = new GameManager(new PlayerDemeter("Pride"), new PlayerDemeter("Doppelganger"), new Board(10, 10)); 
        action = new BuildPortDemeter(gameManager);
        list = new RandomListChooser(); 
        action = new BuildPortDemeter(gameManager);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);


    }

    @Test
    public void testBuildPortDemeterSuccess() throws CantMakeThisActionException {
        Position pos = action.choosePosition(list);

        int before = gameManager.getCurrentPlayer().getBuildings().size();

        PortDemeter port = new PortDemeter(pos);
        port.setOwner(gameManager.getCurrentPlayer());
        gameManager.getCurrentPlayer().addBuilding(port);

        gameManager.setBuildingAtPosition(port, pos.getX(), pos.getY());

        int after = gameManager.getCurrentPlayer().getBuildings().size();

        assertEquals(after, before + 1);
        assertEquals(pos, port.getPosition());
        assertEquals(gameManager.getCurrentPlayer(), port.getOwner());
        

    }








    
}
