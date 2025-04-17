package demeter.actionDemeterTest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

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
        gameManager = new GameManager(new PlayerDemeter("Pride"), new PlayerDemeter("Doppelganger"), new Board(10, 10), TypeGame.DEMETER); 
        action = new PlayRobber(gameManager);
        action2 = new BuyRobber(gameManager);
        list = new FixedListChooser();
        gameManager.setListChooser(list);
        gameManager.getBoard().trucBoard();

        gameManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gameManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);

        gameManager.getOtherPlayer().addRessource(Ressources.WHEAT, 10);
        gameManager.getOtherPlayer().addRessource(Ressources.ORE, 10);
        gameManager.getOtherPlayer().addRessource(Ressources.SHEEP, 10);
        gameManager.getOtherPlayer().addRessource(Ressources.WOOD, 10);


    }



    @Test
    public void testPlayRobberSuccess() throws CantMakeThisActionException{
        
        ((FixedListChooser) list).setFixedValues(1);

        int wheatPlayer1Before = gameManager.getCurrentPlayer().getNumberOfRessources(Ressources.SHEEP);
        int wheatPlayer2Before = gameManager.getOtherPlayer().getNumberOfRessources(Ressources.SHEEP);

        action2.act(); // Buy the robber first

        
        action.act();

        assertEquals(wheatPlayer1Before + wheatPlayer2Before, gameManager.getCurrentPlayer().getNumberOfRessources(Ressources.SHEEP));
        assertEquals(0, gameManager.getOtherPlayer().getNumberOfRessources(Ressources.SHEEP));

    }

    @Test
    public void PlayRobberWithInvalidChoice() throws CantMakeThisActionException{

        ((FixedListChooser) list).setFixedValues(6); 

        assertThrows(CantMakeThisActionException.class, () -> {
            action.act();
        });
    }


    @Test
    public void PlayRobberWithNothingToSteal() throws CantMakeThisActionException{

         ((FixedListChooser) list).setFixedValues(3);

        // S'assurer que l'autre joueur n'a pas de BOIS
        gameManager.getOtherPlayer().spendRessources(Map.of(Ressources.WOOD, 10));
        assertEquals(0, gameManager.getOtherPlayer().getNumberOfRessources(Ressources.WOOD));

        int woodPlayer1Before = gameManager.getCurrentPlayer().getNumberOfRessources(Ressources.WOOD);
        int woodPlayer2Before = gameManager.getOtherPlayer().getNumberOfRessources(Ressources.WOOD);

        // Exécuter l'action
        action2.act(); // Buy the robber first
        action.act();

        // Vérifier que les nombres de BOIS n'ont pas changé (rien à voler) sauf pour le coup d(achat
        // du voleur)
        assertEquals(woodPlayer1Before -1, gameManager.getCurrentPlayer().getNumberOfRessources(Ressources.WOOD));
        assertEquals(woodPlayer2Before, gameManager.getOtherPlayer().getNumberOfRessources(Ressources.WOOD));
    

    }







    
}
