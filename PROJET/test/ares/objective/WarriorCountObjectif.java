package ares.objective;


import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import ares.buildingAres.Army;
import util.Board;
import util.CantMakeThisActionException;
import util.GameManager;
import util.Position;
import util.TypeGame;



public class WarriorCountObjectif {
    private WarriorCountObjective objective;
    private PlayerAres player;
    private PlayerAres opponent;
    private GameManager gm;

    @BeforeEach
    public void setUp() {
        objective = new WarriorCountObjective(10); 
        player = new PlayerAres("Athena", 30);
        opponent = new PlayerAres("Hades", 30);
        gm = new GameManager(player, opponent, new Board(10, 10), TypeGame.ARES);
        player.setObjective(objective);
    }

    private void addArmy(PlayerAres p, int warriors) throws WarriorMinimumException {
        Army army = new Army(warriors);
        army.setOwner(p);
        army.setPosition(new Position(0, 0)); 
        p.addBuilding(army);
    }

    @Test
    public void testIsAccomplished_WithExactlyEnoughWarriors() throws WarriorMinimumException {
        addArmy(player, 5);
        addArmy(player, 5); 

        assertTrue(objective.isAccomplished(player, gm));
    }

    @Test
    public void testIsAccomplished_WithMoreThanEnoughWarriors() throws WarriorMinimumException {
        addArmy(player, 7);
        addArmy(player, 6); 

        assertTrue(objective.isAccomplished(player, gm));
    }

    @Test
    public void testIsNotAccomplished_WithFewerWarriors() throws WarriorMinimumException {
        addArmy(player, 3);
        addArmy(player, 4); 

        assertFalse(objective.isAccomplished(player, gm));
    }

    @Test
    public void testIsNotAccomplished_WithNoWarriors() {
        assertFalse(objective.isAccomplished(player, gm));
    }

    @Test
    public void testGetDescription() {
        assertEquals("Have at least 10 warriors in your team.", objective.getDescription());
    }
}
