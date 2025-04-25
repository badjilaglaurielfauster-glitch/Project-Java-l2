package demeter.actionDemeterTest;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import demeter.PlayerDemeter;
import util.Board;
import util.CantMakeThisActionException;
import util.Exchange3Ressources;
import util.GameManager;
import util.Ressources;
import util.TypeGame;
import util.listChooser.*;




public class Exchange3RessourcesTests {


    private PlayerDemeter player1;
    private PlayerDemeter player2;
    private GameManager gameManager;
    private Exchange3Ressources exchangeRessources;
    private FixedListChooser list;




    @BeforeEach
    public void before(){
        player1 = new PlayerDemeter("Pride");
        player2 = new PlayerDemeter("Doppelganger");
        gameManager = new GameManager(player1, player2, new Board(10, 10), TypeGame.DEMETER);
        gameManager.getBoard().trucBoard();
        exchangeRessources = new Exchange3Ressources(gameManager);
        list = new FixedListChooser();
        gameManager.setListChooser(list);
       
    }

    @Test
    public void testGetRessources(){
        List<Ressources> expectedRessources = List.of(Ressources.values());
        assertEquals(expectedRessources, exchangeRessources.getRessources());
    }


    @Test
    public void testChooseWantedRessources() throws CantMakeThisActionException {
        list.setFixedValues(0,1,2,3);
        Ressources wanted = exchangeRessources.chooseWantedRessources(list);
        assertEquals(Ressources.WOOD, wanted);

       
        Ressources wanted2 = exchangeRessources.chooseWantedRessources(list);
        assertEquals(Ressources.SHEEP, wanted2);
        
    }




    @Test
    public void testExchange3Ressources() throws CantMakeThisActionException {

        player1.addRessource(Ressources.WHEAT, 0);
        player1.addRessource(Ressources.WOOD, 3);
        player1.addRessource(Ressources.SHEEP, 3);
        player1.addRessource(Ressources.ORE, 3);

        list.setFixedValues(1,1);

        exchangeRessources.act();

    
        assertEquals(3, player1.getNumberOfRessources(Ressources.WOOD));
        assertEquals(1, player1.getNumberOfRessources(Ressources.SHEEP));
        assertEquals(3, player1.getNumberOfRessources(Ressources.ORE));
        assertEquals(0, player1.getNumberOfRessources(Ressources.WHEAT));


    }


    }

       

        
    





    

