
package ares.actionAres;


import util.*;
import util.listChooser.FixedListChooser;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;


import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;
import util.listChooser.*;



public class UpgradeArmyinCampTest {
   
    private GameManager gameManager;
    private UpgradeArmyInCamp action;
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
        action = new UpgradeArmyInCamp(gameManager);
        list = new FixedListChooser();
        gameManager.setListChooser(list);
     
    }




   
    @Test
    public void UpgradeWell() throws CantMakeThisActionException, WarriorMinimumException{

        ((FixedListChooser) list).setFixedValues(0);

        List<Position> poses = gameManager.getBoard().getPositions();
        Position pos = poses.get(new Random().nextInt(poses.size()));

       

        Army army = new Army(3);
        army.setPosition(pos);
        army.setOwner(gameManager.getCurrentPlayer());
        gameManager.setBuildingAtPosition(army, pos.getX(), pos.getY());
        gameManager.getCurrentPlayer().addBuilding(army);

    
       
        action.act();


        Island selectedTiles = gameManager.getBoard().getIsland(pos);
        assertTrue(selectedTiles.getBuilding() instanceof Camp);
  

        
        assertEquals(3, gameManager.getCurrentPlayer().getNumberOfRessources(Ressources.WOOD));
        assertEquals(2, gameManager.getCurrentPlayer().getNumberOfRessources(Ressources.ORE));

       
    }


    @Test
    public void UpgradeFaild() throws CantMakeThisActionException,WarriorMinimumException{

        List<Position> poses = gameManager.getBoard().getPositions();
        Position pos = poses.get(new Random().nextInt(poses.size()));

        Army army = new Army(3);
        army.setPosition(pos);
        army.setOwner(gameManager.getCurrentPlayer());
        gameManager.setBuildingAtPosition(army, pos.getX(), pos.getY());
        gameManager.getCurrentPlayer().addBuilding(army);

        gameManager.getCurrentPlayer().removeResource(Ressources.WOOD, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.WHEAT, 5);

       

        assertThrows(CantMakeThisActionException.class,()->  action.act());

    }







}