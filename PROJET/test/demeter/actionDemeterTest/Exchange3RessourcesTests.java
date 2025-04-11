package demeter.actionDemeterTest;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import demeter.PlayerDemeter;
import util.CantMakeThisActionException;
import util.Exchange3Ressources;
import util.GameManager;
import util.Ressources;
import util.listChooser.*;




public class Exchange3RessourcesTests {


    private PlayerDemeter player1;
    private PlayerDemeter player2;
    private GameManager gameManager;
    private Exchange3Ressources exchangeRessources;
    private FixedListChooser list;




    @BeforeEach
    public void before(){
        this.player1 = new PlayerDemeter("Pride");
        this.player2 = new PlayerDemeter("Doppelganger");
        this.gameManager = new GameManager(player1, player2);
        this.exchangeRessources = new Exchange3Ressources(gameManager);
        this.player1.addRessource(Ressources.WHEAT, 10);
        this.player1.addRessource(Ressources.ORE, 10);
        this.player1.addRessource(Ressources.SHEEP, 10);
        this.player1.addRessource(Ressources.WOOD, 10);
        this.list = new FixedListChooser();
        gameManager.setListChooser(list);
       
    }

    @Test
    public void testGetRessources(){
        List<Ressources> expectedRessources = List.of(Ressources.values());
        assertEquals(expectedRessources, exchangeRessources.getRessources());
    }


    @Test
    public void testChooseWantedRessources() throws CantMakeThisActionException {
        
    }




    @Test
    public void testExchange3Ressources() throws CantMakeThisActionException {
        list.setFixedValues(0,1,2,3);
        Ressources wanted = exchangeRessources.chooseWantedRessources(list);
        assertEquals(Ressources.WHEAT, wanted);

       
        Ressources wanted2 = exchangeRessources.chooseWantedRessources(list);
        assertEquals(Ressources.WOOD, wanted2);
    }

       

        
    }





    

