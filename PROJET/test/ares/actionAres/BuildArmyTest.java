package ares.actionAres;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ares.actionAres.*;
import util.GameManager;
import ares.PlayerAres;



public class BuildArmyTest {

    private GameManager game;
    private BuildArmy build;
    private PlayerAres p1;
    private PlayerAres p2;

    @BeforeEach
    public void Initialize(){
        p1 = new PlayerAres("Pride", 30);
        p2 = new PlayerAres("Doppelganger", 30);
        game = new GameManager(p1, p2);
        build = new BuildArmy(game);

    }

    @Test
    public void ActionName(){
        String res = "Construire une armée (cout : 1 blé, 1 mouton, 1 bois)";
        assertEquals(res, build.getActionName());
    }


    @Test
    public void BuildArmy(){
        
    }
}
