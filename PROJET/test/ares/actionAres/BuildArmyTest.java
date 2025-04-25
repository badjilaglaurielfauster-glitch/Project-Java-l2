package ares.actionAres;

import static org.junit.Assert.*;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.PlayerAres;
import ares.WarriorMinimumException;


import util.*;
import util.listChooser.FixedListChooser;
import util.listChooser.ListChooser;



public class BuildArmyTest{

    
    private GameManager gameManager;
    private BuildArmy action;
    private ListChooser list;



    @BeforeEach
    public void setUp(){
       
        Board testBoard = new Board(10, 10);
        gameManager = new GameManager(new PlayerAres("Pride", 30), new PlayerAres("Daniel", 0),testBoard,TypeGame.ARES);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 5);
        action = new BuildArmy(gameManager);
        list = new FixedListChooser();
        gameManager.setListChooser(list);
        gameManager.DetectAllIslands();
        ((FixedListChooser) list).setFixedValues(4,3,2,8);

        try {
            gameManager.Initializes();
        } catch (WarriorMinimumException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }

   


    @Test
    public void testBuildArmySucces() throws CantMakeThisActionException, WarriorMinimumException{

        
        int before = gameManager.getCurrentPlayer().getBuildings().size();


        PlayerAres p1 = (PlayerAres)gameManager.getCurrentPlayer();
        Position pos = p1.getBuildings().get(0).getPosition();
        Island ile = gameManager.getBoard().getIsland(pos);
        int islandId = gameManager.getIslandIdFromTile(ile);
        ArrayList<Island> islands = gameManager.getDetectedIslands().get(islandId);

        Position armyPos = null;
        
        for(Island tile : islands){
            if(tile.getBuilding() == null){
                armyPos = tile.getPosition();
                break;
            }
        }
        assertNotNull("Pas de position libre sur l'île !", armyPos);

        ((FixedListChooser) list).setFixedValues(
        gameManager.getBoard().getPositions().indexOf(armyPos),
        3 // index pour 3 guerriers (puisque [1,2,3,4,5] -> index 2 => 3 guerriers)
    );

       action.act();


       

       

        int after = gameManager.getCurrentPlayer().getBuildings().size();
        assertEquals(before + 1, after);
        

}


   




}