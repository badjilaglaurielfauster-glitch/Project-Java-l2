package ares.actionAres;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.*;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import ares.buildingAres.*;
import util.listChooser.*;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import util.*;



public class PutWarriorInArmyCampTest {



    private GameManager gameManager;
    private PutWarriorInArmyInCamp action;
    private ListChooser list;
    private Board testBoard;
    private Random alea;


    @BeforeEach
    public void Initialize(){
       
        testBoard = new Board(10, 10);
        gameManager = new GameManager(new PlayerAres("Pride", 30), new PlayerAres("Daniel", 30),testBoard, TypeGame.ARES);
        gameManager.getBoard().trucBoard();
        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 5);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 5);
        action = new PutWarriorInArmyInCamp(gameManager);
        list = new FixedListChooser();
        alea = new Random();
        gameManager.setListChooser(list);
    }



    @Test
    public void testAddWarriorInCamp() throws CantMakeThisActionException, WarriorMinimumException{

        ((FixedListChooser) list).setFixedValues(1,0,1);

        PlayerAres player = (PlayerAres)gameManager.getCurrentPlayer();
        Army army = new Army(1);
        Camp camp = new Camp(2);

        List<Position> poses = gameManager.getBoard().getPositions();

        Position posArmy = poses.get(alea.nextInt(poses.size()));
        Position posCamp = poses.get(alea.nextInt(poses.size()));

        while ((posArmy == null || posCamp == null) && posArmy.equals(posCamp) ) {
            posArmy = poses.get(alea.nextInt(poses.size()));
            
        }

        

        army.setPosition(posArmy);
        army.setOwner(player);
        camp.setOwner(player);
        camp.setPosition(posCamp);
        player.addBuilding(army);
        player.addBuilding(camp);
        gameManager.setBuildingAtPosition(army, posArmy.getX(), posArmy.getY());
        gameManager.setBuildingAtPosition(camp, posCamp.getX(), posCamp.getY());

        action.act();

        assertEquals(1, army.getDimension());
        assertEquals(4, camp.getDimension());


             

    }


}
