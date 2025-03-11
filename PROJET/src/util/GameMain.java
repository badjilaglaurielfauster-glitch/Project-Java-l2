package util;


import java.util.Random;

import ares.*;
import ares.actionAres.BuildArmy;
import ares.buildingAres.Camp;
import demeter.PlayerDemeter;
import demeter.buildingDemeter.*;


public class GameMain {

    public static void main(String[] args) {
        GameManager gManager = new GameManager(new PlayerAres("player1",30), new PlayerAres("player2",30));
        gManager.getBoard().trucBoard();
        gManager.getBoard().display(true);
        System.out.println("\n");

        System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
        gManager.printAllPricesBuilds();
        System.out.println("\n");

        System.out.println("\n== Tests pour les actions ==");

        gManager.getCurrentPlayer().addRessource(Ressources.WOOD, 2);
        gManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 2);
        gManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 2);


        BuildArmy army = new BuildArmy(gManager);
        try {
            System.out.println("Exécution de l'action BuildArmy...");
            gManager.getCurrentPlayer().act(army);
            System.out.println("Succès");
        } catch (CantMakeThisActionException e) {
            System.out.println("Exception capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inconnue : " + e.getMessage());
        }
        

        for(Building b : gManager.getCurrentPlayer().getBuildings()){
            System.out.println((b.getType() + " for "+ b.getOwner().getName() + " est a la position " + b.getPosition().getX() + " " + b.getPosition().getY()));
        }

        gManager.getBoard().displayYield();

    }}
