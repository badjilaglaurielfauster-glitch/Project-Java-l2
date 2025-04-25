package ares.objective;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import ares.buildingAres.Army;
import util.*;

public class TileConquestObjectiveTest {
    private TileConquestObjective objective;
    private GameManager gameManager;
    private PlayerAres player1;
    private PlayerAres player2;

    @BeforeEach
    public void setUp() {
        objective = new TileConquestObjective(5);
        player1 = new PlayerAres("Athena", 30);
        player2 = new PlayerAres("Zeus", 30);
        player1.setObjective(objective);

        Board board = new Board(10, 10);
        gameManager = new GameManager(player1, player2, board, TypeGame.ARES);
        gameManager.getBoard().trucBoard();
        gameManager.DetectAllIslands();
    }

    @Test
    public void testIsAccomplished_WhenEnoughTilesControlled() throws CantMakeThisActionException, WarriorMinimumException {
        int count = 0;
        for (int i = 0; i < gameManager.getBoard().getRows(); i++) {
            for (int j = 0; j < gameManager.getBoard().getColumns(); j++) {
                if (count >= 5) break;
                Island island = gameManager.getBoard().getIslandAtPostion(i, j);
                if (island != null && !island.getType().equals("SeaTile")) {
                    Army army = new Army(2);
                    Position pos = island.getPosition();
                    army.setOwner(player1);
                    army.setPosition(pos);
                    player1.addBuilding(army);
                    gameManager.setBuildingAtPosition(army, pos.getX(), pos.getY());
                    count++;
                }
            }
            if (count >= 5) break;
        }

        assertTrue(objective.isAccomplished(player1, gameManager),
                "Objective should be accomplished when 5 tiles are controlled.");
    }

    @Test
    public void testIsNotAccomplished_WhenNotEnoughTilesControlled() throws CantMakeThisActionException, WarriorMinimumException {
        int count = 0;
        for (int i = 0; i < gameManager.getBoard().getRows(); i++) {
            for (int j = 0; j < gameManager.getBoard().getColumns(); j++) {
                if (count >= 3) break;
                Island island = gameManager.getBoard().getIslandAtPostion(i, j);
                if (island != null && !island.getType().equals("SeaTile")) {
                    Army army = new Army(2);
                    Position pos = island.getPosition();
                    army.setOwner(player1);
                    army.setPosition(pos);
                    player1.addBuilding(army);
                    gameManager.setBuildingAtPosition(army, pos.getX(), pos.getY());
                    count++;
                }
            }
            if (count >= 3) break;
        }

        assertFalse(objective.isAccomplished(player1, gameManager),
                "Objective should not be accomplished when less than 5 tiles are controlled.");
    }

    @Test
    public void testGetDescription() {
        assertEquals("Control 5 tiles on the board.", objective.getDescription());
    }
}
