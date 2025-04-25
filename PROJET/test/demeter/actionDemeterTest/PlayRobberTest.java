package demeter.actionDemeterTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import demeter.PlayerDemeter;
import demeter.actionDemeter.BuyRobber;
import demeter.actionDemeter.PlayRobber;
import util.*;
import util.listChooser.*;

public class PlayRobberTest {
    private GameManager gameManager;
    private ListChooser list;
    private PlayRobber action;
    private BuyRobber action2;


    @BeforeEach
    public void setUp() {
        PlayerDemeter p1 = new PlayerDemeter("Pride");
        PlayerDemeter p2 = new PlayerDemeter("Doppelganger");
        List<Player> players = new ArrayList<>();
        players.add(p1);
        players.add(p2);
        gameManager = new GameManager(p1,p2,new Board(10, 10), TypeGame.DEMETER);
        action = new PlayRobber(gameManager);
        action2 = new BuyRobber(gameManager);
        list = new FixedListChooser();
        gameManager.setListChooser(list);
        ((FixedListChooser) list).setFixedValues(0,0,0);
        gameManager.getBoard().trucBoard();

        

        for(Ressources r : Ressources.values()){
            gameManager.getCurrentPlayer().addRessource(r, 10);
            gameManager.swapPlayer();
            gameManager.getCurrentPlayer().addRessource(r, 10);

        }



    }



    @Test
    public void testPlayRobberSuccess() throws CantMakeThisActionException{
        ((FixedListChooser) list).setFixedValues(0,0,1,1);

        PlayerDemeter voleur = (PlayerDemeter) gameManager.getCurrentPlayer();
        
        PlayerDemeter victime = (PlayerDemeter) gameManager.choosePlayer(list);
        

        

        int sheepVoleurAvant = voleur.getNumberOfRessources(Ressources.SHEEP);
        int sheepVictimeAvant = victime.getNumberOfRessources(Ressources.SHEEP);

        action2.act();
        action.act();

        assertEquals(sheepVictimeAvant, voleur.getNumberOfRessources(Ressources.SHEEP));
        assertEquals(10, victime.getNumberOfRessources(Ressources.SHEEP));
        

    }

    @Test
    public void PlayRobberWithInvalidChoice() throws CantMakeThisActionException{

        ((FixedListChooser) list).setFixedValues(6); 

        assertThrows(CantMakeThisActionException.class, () -> {
            action.act();
        });
    }


    





    
}
