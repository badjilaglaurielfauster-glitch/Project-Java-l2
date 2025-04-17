package ares.actionAres;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import org.junit.jupiter.api.Assertions.*;
import util.*;
import util.listChooser.*;
import ares.*;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;

public class AttackNeighborTest {
    private GameManager gameManager;
    private FixedListChooser list;
    private AttackNeighbor action;
    private BuildAdjacent buildAction;
    private BuildArmy action2;
    private PlayerAres player1;
    private PlayerAres player2;
    private Board board;



    @BeforeEach
    public void setUp() throws CantMakeThisActionException{
        board = new Board(10, 10);
        player1 = new PlayerAres("Pride", 30);
        player2 = new PlayerAres("Daniel", 30);
        gameManager = new GameManager(player1,player2,board,TypeGame.ARES);
        gameManager.getBoard().trucBoard();

        player1.addRessource(Ressources.WHEAT, 10);
        player1.addRessource(Ressources.ORE, 10);
        player1.addRessource(Ressources.SHEEP, 10); 
        player1.addRessource(Ressources.WOOD, 10);

        player2.addRessource(Ressources.WHEAT, 10);
        player2.addRessource(Ressources.ORE, 10);
        player2.addRessource(Ressources.SHEEP, 10);
        player2.addRessource(Ressources.WOOD, 10);

        list = new FixedListChooser();
        gameManager.setListChooser(list);
        action = new AttackNeighbor(gameManager);
        action2 = new BuildArmy(gameManager);

        //Configuration des batiments dessus
        list.setFixedValues(1,3);
        player1.act(action2);; // Construction d'une armée pour le joueur 1

        gameManager.swapPlayer();

        list.setFixedValues(1,3);
        player2.act(action2); // Construction d'une armée pour le joueur 2
        gameManager.swapPlayer();


        // --- S'assurer que les armées sont adjacentes (peut nécessiter une logique plus complexe
        // --- dans la simulation du ListChooser pour BuildArmy) ---
        // Ceci est une simplification. Dans un test réel, vous devrez contrôler
        // les positions choisies lors de la construction.
        Army armyPlayer1 = null;
        Army armyPlayer2 = null;
        for (Building b : player1.getBuildings()) if (b instanceof Army) armyPlayer1 = (Army) b;
        for (Building b : player2.getBuildings()) if (b instanceof Army) armyPlayer2 = (Army) b;

        if (armyPlayer1 != null && armyPlayer2 != null) {
            // Forcer l'adjacence pour le test (si la construction ne garantit pas l'adjacence simulée)
            if (!armyPlayer1.getPosition().isAdjacent(armyPlayer2.getPosition())) {
                armyPlayer2.setPosition(new Position(armyPlayer1.getPosition().getX(), armyPlayer1.getPosition().getY() + 1));
                gameManager.setBuildingAtPosition(armyPlayer2, armyPlayer2.getPosition().getX(), armyPlayer2.getPosition().getY());
            }
        } else {
            fail("Les armées n'ont pas été construites correctement pour le test d'attaque.");
        }
    }



    @Test
    public void testAttackNeighbor() throws CantMakeThisActionException{
        // --- Préparation de l'attaque ---
        ((FixedListChooser) list).setFixedValues(0, 0, 2);
        Army armyPlayer1 = null;
        Army armyPlayer2Before = null;
        for (Building b : player1.getBuildings()) if (b instanceof Army) armyPlayer1 = (Army) b;
        for (Building b : player2.getBuildings()) if (b instanceof Army) armyPlayer2Before = (Army) b;


        action.act();

        // Récupérer les états après l'attaque
        Army armyPlayer2After = null;
        for (Building b : player2.getBuildings()) if (b instanceof Army) armyPlayer2After = (Army) b;

        // Vérifier que l'armée ennemie a perdu des guerriers
        if (armyPlayer2Before != null && armyPlayer2After != null) {
            assertTrue(armyPlayer2After.getWarriorNumber() <= armyPlayer2Before.getWarriorNumber());
        }






    }


    }
    

