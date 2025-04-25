package demeter.actionDemeterTest;


import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import demeter.PlayerDemeter;
import demeter.actionDemeter.ExchangeRessourcesViaPort;
import util.Board;
import util.CantMakeThisActionException;
import util.GameManager;
import util.Ressources;
import util.TypeGame;
import util.listChooser.FixedListChooser;

public class ExchangeViaPortTest {

    private PlayerDemeter player1;
    private PlayerDemeter player2;
    private GameManager gameManager;
    private ExchangeRessourcesViaPort exchangeRessources;
    private FixedListChooser list;

    @BeforeEach
    public void before(){
        player1 = new PlayerDemeter("Pride");
        player2 = new PlayerDemeter("Doppelganger");
        gameManager = new GameManager(player1, player2, new Board(10, 10), TypeGame.DEMETER);
        gameManager.getBoard().trucBoard();
        exchangeRessources = new ExchangeRessourcesViaPort(gameManager);
        list = new FixedListChooser();
        gameManager.setListChooser(list);
    }


    @Test
    public void testGetExchangeRessources() {
        List<Ressources> expectedRessources = List.of(Ressources.values());
        assertEquals(expectedRessources, exchangeRessources.getRessources()); 
    }


    @Test
    public void testChooseWantedRessources() throws CantMakeThisActionException {
        list.setFixedValues(0,1,2,3);
        Ressources wanted = exchangeRessources.choosewantedRessources(list);
        assertEquals(Ressources.WOOD, wanted);


        Ressources wanted2 = exchangeRessources.choosewantedRessources(list);
        assertEquals(Ressources.SHEEP, wanted2);
        
    }


    @Test
    public void testChooseGivenRessources() throws CantMakeThisActionException {
        list.setFixedValues(0,1,2,3);
        Ressources given = exchangeRessources.chooseGivenRessources(list);
        assertEquals(Ressources.WOOD, given);


        Ressources given2 = exchangeRessources.chooseGivenRessources(list);
        assertEquals(Ressources.SHEEP, given2);
        
    }

    @Test
    public void testMakeExchange() throws CantMakeThisActionException {
        player1.addRessource(Ressources.WOOD, 5);
        player1.addRessource(Ressources.SHEEP, 5);
        player1.addRessource(Ressources.ORE, 5);
        player1.addRessource(Ressources.WHEAT, 5);
        
        exchangeRessources.makeExchange(Ressources.WOOD, Ressources.SHEEP);
        
        assertEquals(3, player1.getNumberOfRessources(Ressources.WOOD));
        assertEquals(6, player1.getNumberOfRessources(Ressources.SHEEP));
    }







    
}
