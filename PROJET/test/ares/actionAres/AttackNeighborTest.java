package ares.actionAres;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.*;
import ares.buildingAres.Army;
import util.*;
import util.listChooser.*;



public class AttackNeighborTest {
    private GameManager gameManager;
    private FixedListChooser list;
    private AttackNeighbor action;

    private PlayerAres player1;
    private PlayerAres player2;
    private Board board;
 

    @BeforeEach
    public void setUp() throws CantMakeThisActionException {
        board = new Board(10, 10);
        player1 = new PlayerAres("Pride", 30);
        player2 = new PlayerAres("Daniel", 30);
        gameManager = new GameManager(player1, player2, board, TypeGame.ARES);
       
        for(Ressources r : Ressources.values()){
            player1.addRessource(r, 10);
            player2.addRessource(r, 10);

        }

        gameManager.getBoard().trucBoard();
        list = new FixedListChooser();
        gameManager.setListChooser(list);
        action = new AttackNeighbor(gameManager);

        list.setFixedValues(3,2,2,3,1,1);

        try {
            gameManager.Initializes();
            System.out.println();
        } catch (WarriorMinimumException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        
}



    

    @Test
    public void testAttack() throws CantMakeThisActionException{
        Building res1 = player1.getBuildings().get(0);
        Building res2 = player2.getBuildings().get(0);
        Position pos1 = res1.getPosition();
        Position pos2 = res2.getPosition();

        Island ile1 = gameManager.getBoard().getIsland(pos1);
        Island ile2 = gameManager.getBoard().getIsland(pos2);



        action.act();

        if(ile1.getBuilding() == null){
            assertEquals(res2, ile2.getBuilding());
            assertEquals(1, res2.getDimension());
        }
        else{
            assertEquals(res1, ile1.getBuilding());
            assertEquals(1, res1.getDimension());
        }
      
    }













}