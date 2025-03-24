<<<<<<< HEAD
package ares.actionAres;

import static org.junit.Assert.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;

import java.io.*;

import java.util.List;

import java.util.Random;

import org.junit.jupiter.api.*;

import ares.PlayerAres;

import util.*;


public class BuildPortAresTest {

    private final ByteArrayOutputStream testOut = new ByteArrayOutputStream();
    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private GameManager gameManager;
    private BuildPortAres action;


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
        action = new BuildPortAres(gameManager);
    }

    @AfterEach
    public void restoreSystemInOut(){
        System.setIn(systemIn);
        System.setOut(systemOut);
    }

    @Test
    public void testCreationPort() throws CantMakeThisActionException{

        
        int before = gameManager.getCurrentPlayer().getBuildings().size();

        List<Position> poses = gameManager.getBoard().getPositions();

        Position pos = poses.get(new Random().nextInt(poses.size()));

       
        String input = pos.getX() + " " + pos.getY() + "\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

   

        if(gameManager.isValidPortPosition(pos.getX(), pos.getY(), gameManager.getBoard())){

            action.act();

        int after = gameManager.getCurrentPlayer().getBuildings().size();

        if(after == before+1){
            Building placedBuilding = gameManager.getBoard().getIslandAtPostion(pos.getX(), pos.getY()).getBuilding();
        assertNotNull("Le bâtiment aurait dû être placé", placedBuilding);
         assertEquals("Le bâtiment placé doit être un port", "Port", placedBuilding.getType());
        }
        }

        

        else{
            int after2 = gameManager.getCurrentPlayer().getBuildings().size();
            assertEquals("Position invalide port non ajouté",before,after2);
        }
    }


    @Test
    public void testCreationPortFailed() throws CantMakeThisActionException{
        gameManager.getCurrentPlayer().removeResource(Ressources.WOOD, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.WHEAT, 5);

        
        String input = "3 4\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));


        assertThrows(CantMakeThisActionException.class, () -> action.act());
    }




    
}
=======
package ares.actionAres;

import static org.junit.Assert.*;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertThrows;

import java.io.*;

import java.util.List;

import java.util.Random;

import org.junit.jupiter.api.*;
import org.junit.jupiter.api.BeforeEach;

import ares.PlayerAres;

import util.*;


public class BuildPortAresTest {

    private final ByteArrayOutputStream testOut = new ByteArrayOutputStream();
    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private GameManager gameManager;
    private BuildPortAres action;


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
        action = new BuildPortAres(gameManager);
    }

    @AfterEach
    public void restoreSystemInOut(){
        System.setIn(systemIn);
        System.setOut(systemOut);
    }

    @Test
    public void testCreationPort() throws CantMakeThisActionException{

        
        int before = gameManager.getCurrentPlayer().getBuildings().size();

        List<Position> poses = gameManager.getBoard().getPositions();

        Position pos = poses.get(new Random().nextInt(poses.size()));

       
        String input = pos.getX() + " " + pos.getY() + "\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

   

        if(gameManager.isValidPortPosition(pos.getX(), pos.getY(), gameManager.getBoard())){

            action.act();

        int after = gameManager.getCurrentPlayer().getBuildings().size();

        if(after == before+1){
            Building placedBuilding = gameManager.getBoard().getIslandAtPostion(pos.getX(), pos.getY()).getBuilding();
        assertNotNull("Le bâtiment aurait dû être placé", placedBuilding);
         assertEquals("Le bâtiment placé doit être un port", "Port", placedBuilding.getType());
        }
        }

        

        else{
            int after2 = gameManager.getCurrentPlayer().getBuildings().size();
            assertEquals("Position invalide port non ajouté",before,after2);
        }
    }


    @Test
    public void testCreationPortFailed() throws CantMakeThisActionException{
        gameManager.getCurrentPlayer().removeResource(Ressources.WOOD, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.WHEAT, 5);

        
        String input = "3 4\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));


        assertThrows(CantMakeThisActionException.class, () -> action.act());
    }




    
}
>>>>>>> 022be95cd93f5c3770c154122bd40e37d939e10f
