package ares.actionAres;

import java.util.*;

import ares.PlayerAres;

import static org.junit.Assert.*;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.beans.Transient;
import java.io.*;
import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.actionAres.BuildArmy;
import util.*;



public class PutWarriorInArmyCampTest {


    private final ByteArrayOutputStream testOut = new ByteArrayOutputStream();
    private final InputStream systemIn = System.in;
    private final PrintStream systemOut = System.out;
    private GameManager gameManager;
    private UpgradeArmyInCamp action;


    @BeforeEach
    public void Initialize(){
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



    @Test
    public void testAddWarriorInCamp() throws CantMakeThisActionException{


        

    }


    






}
