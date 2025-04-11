package ares.actionAres;

import static org.junit.Assert.*;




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
        gameManager = new GameManager(new PlayerAres("Pride", 30), new PlayerAres("Daniel", 0),testBoard);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 5);
        action = new BuildArmy(gameManager);
        list = new FixedListChooser();
        gameManager.setListChooser(list);
    }

   


    @Test
    public void testBuildArmySucces() throws CantMakeThisActionException, WarriorMinimumException{

        ((FixedListChooser) list).setFixedValues(0,0);
        int before = gameManager.getCurrentPlayer().getBuildings().size();

        action.act();

        int after = gameManager.getCurrentPlayer().getBuildings().size();
        assertEquals(before + 1, after);
        

}


   




}