package ares.objective;

import static org.junit.jupiter.api.Assertions.*;

import java.lang.reflect.Array;
import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import ares.buildingAres.Army;
import ares.objective.*;
import util.*;





public class IslandConquestTest {
    private IslandConquestObjective objective;
    private GameManager gameManager;
    private PlayerAres player1;
    private PlayerAres player2;

    @BeforeEach
    public void setUp() {
        objective = new IslandConquestObjective();
        player1 = new PlayerAres("Pride", 30);
        player2 = new PlayerAres("Drake", 30);
        player1.setObjective(objective);
        Board testBoard = new Board(10, 10);
        gameManager = new GameManager(player1, player2, testBoard, TypeGame.ARES);
        gameManager.getBoard().trucBoard();
        gameManager.DetectAllIslands();

        
       
    }


    @Test
    public void testIsAccomplished() throws CantMakeThisActionException, WarriorMinimumException {

        Integer islandId = gameManager.getDetectedIslands().keySet().iterator().next();
        ArrayList<Island> islands = gameManager.getDetectedIslands().get(islandId);
        ArrayList<Island> islands2 = gameManager.getDetectedIslands().get(islandId+1);

        // Placer une armée sur chaque tuile de l'île

        for (Island island : islands) {
            Army army = new Army(2);
            Position position = island.getPosition();
            army.setOwner(player1);
            army.setPosition(position);
            player1.addBuilding(army);
            gameManager.setBuildingAtPosition(army, position.getX(), position.getY());
        }

        while(islands2.size() < 3) {
            islandId++;
            islands2 = gameManager.getDetectedIslands().get(islandId);
        }

        for (Island island : islands2) {
            Army army = new Army(2);
            Position position = island.getPosition();
            army.setOwner(player1);
            army.setPosition(position);
            player1.addBuilding(army);
            gameManager.setBuildingAtPosition(army, position.getX(), position.getY());
        }

        assertTrue(objective.isAccomplished(player1, gameManager),
                "Objective should be accomplished when the player has conquered an entire island.");
    }
      




    @Test
    public void testIsNotAccomplished() throws CantMakeThisActionException, WarriorMinimumException {
        // Test when the player has not conquered an entire island
        Integer islandId = gameManager.getDetectedIslands().keySet().iterator().next();
        System.out.println("islandId: " + islandId);
        System.out.println("Nombre de tuile dans l'ile :"+ gameManager.getDetectedIslands().get(islandId).size());
        ArrayList<Island> islands = gameManager.getDetectedIslands().get(islandId);

        // Placer une armée uniquement sur UNE tuile de l'île
        Island island = islands.get(0);
        Army army = new Army(2);
        Position position = island.getPosition();
        army.setOwner(player1);
        army.setPosition(position);
        player1.addBuilding(army);
        gameManager.setBuildingAtPosition(army, position.getX(), position.getY());

        assertFalse(objective.isAccomplished(player1, gameManager));
    }
}
