<<<<<<< HEAD
package ares.actionAres;


import util.*;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.*;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;



public class UpgradeArmyinCampTest {
    private final ByteArrayOutputStream testOut = new ByteArrayOutputStream();
    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private GameManager gameManager;
    private UpgradeArmyInCamp action;


    @BeforeEach
    public void setUp(){
        System.setOut(new PrintStream(testOut));
       
        Board testBoard = new Board(10, 10);
        gameManager = new GameManager(new PlayerAres("Pride", 30), new PlayerAres("Daniel", 0),testBoard);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 5);
        action = new UpgradeArmyInCamp(gameManager);
     
    }


    @AfterEach
    public void restoreSystemInOut(){
    System.setIn(systemIn);
    System.setOut(systemOut);
    }




   
    @Test
    public void UpgradeWell() throws CantMakeThisActionException, WarriorMinimumException{

        List<Position> poses = gameManager.getBoard().getPositions();
        Position pos = poses.get(new Random().nextInt(poses.size()));

        Army army = new Army(3);
        army.setPosition(pos);
        army.setOwner(gameManager.getCurrentPlayer());
        gameManager.setBuildingAtPosition(army, pos.getX(), pos.getY());
        gameManager.getCurrentPlayer().addBuilding(army);

        String input = pos.getX() + " " + pos.getY() + "\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        action.act();

        Building res = gameManager.getBoard().getIsland(pos).getBuilding();

        assertTrue(res instanceof Camp);
        assertEquals(res.getDimension(), army.getDimension());
        
        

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









=======
package ares.actionAres;


import util.*;

import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.*;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;



public class UpgradeArmyinCampTest {
    private final ByteArrayOutputStream testOut = new ByteArrayOutputStream();
    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private GameManager gameManager;
    private UpgradeArmyInCamp action;


    @BeforeEach
    public void setUp(){
        System.setOut(new PrintStream(testOut));
       
        Board testBoard = new Board(10, 10);
        gameManager = new GameManager(new PlayerAres("Pride", 30), new PlayerAres("Daniel", 0),testBoard);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 5);
        action = new UpgradeArmyInCamp(gameManager);
     
    }


    @AfterEach
    public void restoreSystemInOut(){
    System.setIn(systemIn);
    System.setOut(systemOut);
    }




   
    @Test
    public void UpgradeWell() throws CantMakeThisActionException, WarriorMinimumException{

        List<Position> poses = gameManager.getBoard().getPositions();
        Position pos = poses.get(new Random().nextInt(poses.size()));

       
        String input = pos.getX() + " " + pos.getY() + "\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

       if(gameManager.isValidBuildingPosition(pos.getX(), pos.getY(), gameManager.getBoard())){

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









>>>>>>> 022be95cd93f5c3770c154122bd40e37d939e10f
}