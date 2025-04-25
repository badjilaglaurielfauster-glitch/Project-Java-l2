package ares.actionAres;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.PlayerAres;
import util.*;

public class Add5WarriorsInStockTest {

    private GameManager gameManager;
    private Add5WarriorInStock action;
    private Board testBoard;


    @BeforeEach
    public void Initialize(){
        testBoard = new Board(10, 10);
        testBoard = new Board(10, 10);
        gameManager = new GameManager(new PlayerAres("Pride", 30), new PlayerAres("Daniel", 30),testBoard,TypeGame.ARES);
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 5);
        action = new Add5WarriorInStock(gameManager);
    }

    @Test
    public void testAddWarriors()throws CantMakeThisActionException{
        int before = ((PlayerAres) gameManager.getCurrentPlayer()).getWarrior();

        action.act();

        int after = ((PlayerAres) gameManager.getCurrentPlayer()).getWarrior();

        assertEquals(before+5,after,"5 guerriers ont été ajoutées");

    }

    @Test
    public void addWarriorFailed() throws CantMakeThisActionException{
        gameManager.getCurrentPlayer().removeResource(Ressources.WOOD, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().removeResource(Ressources.WHEAT, 5);

        assertThrows(CantMakeThisActionException.class, () -> action.act());
    }


    
}
