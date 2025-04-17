package demeter.actionDemeterTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;

import demeter.PlayerDemeter;
import demeter.actionDemeter.BuildFarm;
import util.Board;
import util.*;
import util.listChooser.*;


public class BuildFarmTest {
    private GameManager gameManager;
    private ListChooser list;
    private BuildFarm action;


    @BeforeEach
    public void setUp() {
        gameManager = new GameManager(new PlayerDemeter("Pride"), new PlayerDemeter("Doppelganger"), new Board(10, 10), TypeGame.DEMETER); 
        
        list = new FixedListChooser(); 
        gameManager.setListChooser(list);
        action = new BuildFarm(gameManager);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);



    }


    @Test
    public void testBuildFarmSuccess() throws CantMakeThisActionException {
        ((FixedListChooser) list).setFixedValues(0, 0); 
        int before = gameManager.getCurrentPlayer().getBuildings().size();

        action.act(); 

        int after = gameManager.getCurrentPlayer().getBuildings().size();

        assertEquals(after, before + 1);
    
}


}
