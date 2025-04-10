package demeter.actionDemeterTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import demeter.PlayerDemeter;
import demeter.actionDemeter.BuildFarm;
import demeter.buildingDemeter.Farm;
import util.Board;
import util.*;
import util.listChooser.*;


public class BuildFarmTest {
    private GameManager gameManager;
    private ListChooser list;
    private BuildFarm action;


    @BeforeEach
    public void setUp() {
        gameManager = new GameManager(new PlayerDemeter("Pride"), new PlayerDemeter("Doppelganger"), new Board(10, 10)); 
        action = new BuildFarm(gameManager);
        list = new RandomListChooser(); 
        action = new BuildFarm(gameManager);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);



    }


    @Test
    public void testBuildFarmSuccess() throws CantMakeThisActionException {
        Position pos = action.choosePosition(list);

        Farm farm = new Farm(1);
        int before = gameManager.getCurrentPlayer().getBuildings().size();

        gameManager.setBuildingAtPosition(farm, pos.getX(), pos.getY());

        int after = gameManager.getCurrentPlayer().getBuildings().size();

        assertEquals(after, before + 1);
    
}


}
