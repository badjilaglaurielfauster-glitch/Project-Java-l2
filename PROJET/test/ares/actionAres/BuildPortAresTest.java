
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
import ares.buildingAres.PortAres;
import util.*;
import util.listChooser.ListChooser;
import util.listChooser.RandomListChooser;


public class BuildPortAresTest {

    private GameManager gameManager;
    private BuildPortAres action;
    private ListChooser list;


    @BeforeEach
    public void setUp(){
       
        Board testBoard = new Board(10, 10);
        gameManager = new GameManager(new PlayerAres("Pride", 30), new PlayerAres("Daniel", 0),testBoard);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 5);
        action = new BuildPortAres(gameManager);
        list = new RandomListChooser();
    }

   

    @Test
    public void testCreationPort() throws CantMakeThisActionException{
    	
    	int before = gameManager.getCurrentPlayer().getBuildings().size();
    	
    	Position pos = action.choosePosition(list);
    	
    	PortAres port = new PortAres(pos);
    	
    	gameManager.setBuildingAtPosition(port, pos.getX(), pos.getY());
    	
    	int after = gameManager.getCurrentPlayer().getBuildings().size();
    	
    	assertEquals(after, before);  

    }






    
}

