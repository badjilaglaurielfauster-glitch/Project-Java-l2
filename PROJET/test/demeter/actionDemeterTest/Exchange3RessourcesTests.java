package demeter.actionDemeterTest;
import static org.junit.jupiter.api.Assertions.*;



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
    private ListChooser list;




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
        list = new FixedListChooser();
       
    }


    @Test
    public void testExchange3Ressources() throws CantMakeThisActionException {

        Ressources wanted = exchangeRessources.chooseWantedRessources(list);
        Ressources give = exchangeRessources.chooseGiveRessources(list);

        int wantedAmount = 1;
        int giveAmount = 3;

        // Calculer avant l'échange
        int before = player1.getNumberOfRessources(wanted);
        int beforeGive = player1.getNumberOfRessources(give);

        // S'assurer que le joueur a suffisamment de ressources à donner
        assertTrue(player1.getNumberOfRessources(give) >= giveAmount);

        // Effectuer l'échange
        player1.removeResource(give, giveAmount);
        player1.addRessource(wanted, wantedAmount);

        // Vérifier que le joueur a le bon nombre de ressources après l'échange
        assertEquals(player1.getNumberOfRessources(wanted), before + 1);
        assertEquals(player1.getNumberOfRessources(give), beforeGive - giveAmount);
    }

       

        
    }





    

