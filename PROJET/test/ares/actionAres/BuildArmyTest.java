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
import ares.WarriorMinimumException;
import ares.actionAres.BuildArmy;
import ares.buildingAres.Army;
import util.*;
import util.listChooser.ListChooser;
import util.listChooser.RandomListChooser;


public class BuildArmyTest{

    
    private GameManager gameManager;
    private BuildArmy action;
    ListChooser list;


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
        list = new RandomListChooser();
    }

   


    @Test
    public void testBuildArmySucces() throws CantMakeThisActionException, WarriorMinimumException{
        Position pos = action.choosePosition(list);
        int number = action.chooseNumberOfWarrior(list);
        Army army = new Army(number);
        int before = gameManager.getCurrentPlayer().getBuildings().size();

        gameManager.setBuildingAtPosition(army, pos.getX(), pos.getY());

        int after = gameManager.getCurrentPlayer().getBuildings().size();

        assertEquals(after, before+1);

        

}


   




}