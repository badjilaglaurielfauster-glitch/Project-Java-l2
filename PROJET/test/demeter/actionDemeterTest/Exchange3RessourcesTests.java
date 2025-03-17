package demeter.actionDemeterTest;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import demeter.PlayerDemeter;
import demeter.actionDemeter.Exchange3Ressources;
import util.GameManager;



public class Exchange3RessourcesTests {


    private PlayerDemeter player1;
    private PlayerDemeter player2;
    private GameManager gameManager;
    private Exchange3Ressources exchangeRessources;
    @BeforeEach
    public void before(){
        this.player1 = new PlayerDemeter(null);
        this.player2 = new PlayerDemeter(null);
    }


    
}
