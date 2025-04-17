
package ares.actionAres;

import static org.junit.Assert.*;
import static org.junit.Assert.assertEquals;


import org.junit.jupiter.api.*;
import org.junit.jupiter.api.BeforeEach;

import ares.PlayerAres;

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
    }

   

    @Test
    public void testCreationPort() throws CantMakeThisActionException{

        ((FixedListChooser) list).setFixedValues(0,0);
    	
    	int before = gameManager.getCurrentPlayer().getBuildings().size();
    	
    	action.act();
    	int after = gameManager.getCurrentPlayer().getBuildings().size();
    	
    	assertEquals(after, before+1);  

    }






    
}

