
package ares.actionAres;

import static org.junit.Assert.*;

import java.util.ArrayList;


import org.junit.jupiter.api.*;

import ares.PlayerAres;
import ares.WarriorMinimumException;

import util.*;
import util.listChooser.FixedListChooser;
import util.listChooser.ListChooser;



public class BuildPortAresTest {

    private GameManager gameManager;
    private BuildPortAres action;
    private ListChooser list;


    @BeforeEach
    public void setUp(){
       
        Board testBoard = new Board(10, 10);
        gameManager = new GameManager(new PlayerAres("Pride", 30), new PlayerAres("Daniel", 0),testBoard, TypeGame.ARES);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 5);
        action = new BuildPortAres(gameManager);
        list = new FixedListChooser();
        gameManager.setListChooser(list);
        ((FixedListChooser) list).setFixedValues(5,6,4,3);
        try {
            gameManager.Initializes();
        } catch (WarriorMinimumException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        gameManager.DetectAllIslands();
       
    }

   

    @Test
    public void testCreationPort() throws CantMakeThisActionException, WarriorMinimumException{

        int before = gameManager.getCurrentPlayer().getBuildings().size();

        PlayerAres p1 = (PlayerAres)gameManager.getCurrentPlayer();
        Position pos = p1.getBuildings().get(0).getPosition();
        Island ile = gameManager.getBoard().getIsland(pos);
        int islandId = gameManager.getIslandIdFromTile(ile);
        ArrayList<Island> islands = gameManager.getDetectedIslands().get(islandId);

        Position portPos =  null;

        for(Island tile : islands){
            if(tile.getBuilding() == null){
                portPos = tile.getPosition();
                break;
              }
        }

        assertNotNull("Pas de position libre sur l'île !", portPos);

        ((FixedListChooser) list).setFixedValues(
            gameManager.getBoard().getPositions().indexOf(portPos),
            3 // index pour 3 guerriers (puisque [1,2,3,4,5] -> index 2 => 3 guerriers)
        );

        action.act();

        
        int after = gameManager.getCurrentPlayer().getBuildings().size();
        assertEquals(before + 1, after);

  
 
    }






    
}

