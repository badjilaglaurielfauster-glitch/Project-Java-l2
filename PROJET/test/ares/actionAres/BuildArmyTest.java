package ares.actionAres;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.*;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.PlayerAres;
import ares.actionAres.BuildArmy;
import util.*;


public class BuildArmyTest{

    private final ByteArrayOutputStream testOut = new ByteArrayOutputStream();
    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private GameManager gameManager;
    private BuildArmy action;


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
        action = new BuildArmy(gameManager);
    }

    @AfterEach
    public void restoreSystemInOut(){
        System.setIn(systemIn);
        System.setOut(systemOut);
    }


    @Test
    public void testBuildArmySucces() throws CantMakeThisActionException{

        int before = gameManager.getCurrentPlayer().getBuildings().size();

        
        List<Position> poses = gameManager.getBoard().getPositions();

        Position pos = poses.get(new Random().nextInt(poses.size()));

       
        String input = pos.getX() + " " + pos.getY() + "\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));



    if (gameManager.isValidBuildingPosition(pos.getX(), pos.getY(), gameManager.getBoard())) {
        action.act();

        int after = gameManager.getCurrentPlayer().getBuildings().size();

        
        assertEquals("Le bâtiment aurait dû être placé", before + 1, after);

        Building b = gameManager.getBoard().getIslandAtPostion(pos.getX(), pos.getY()).getBuilding();
        assertNotNull("Le bâtiment aurait dû être placé", b);
        assertEquals("Le bâtiment placé doit être un port", "Army", b.getType());
    } else {
        
        int after2 = gameManager.getCurrentPlayer().getBuildings().size();
        assertEquals("Position invalide armée non ajoutée", before, after2);
    }


}


    @Test
    public void testBuildArmyFaild() throws CantMakeThisActionException{
        gameManager.getCurrentPlayer().removeResource(Ressources.WOOD, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.WHEAT, 5);

        
        String input = "2 2\n";
        System.setIn(new ByteArrayInputStream(input.getBytes()));

        assertThrows(CantMakeThisActionException.class, () -> action.act());
    }





}