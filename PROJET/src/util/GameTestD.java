package util;

import demeter.actionDemeter.*;
import demeter.*;


public class GameTestD {

    public static void main(String[] args) {

        GameManager gManager = new GameManager(new PlayerDemeter("Doppelganger"), new PlayerDemeter("Adidas"));
        gManager.getBoard().trucBoard();
        gManager.getBoard().display(true);
        System.out.println("\n");

        System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
        gManager.printAllPricesBuilds();
        System.out.println("\n");

        
        gManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);


        System.out.println("Tour de " + gManager.getCurrentPlayer().getName());

        System.out.println("\n== Tests pour les actions du jeu Demeter ==");

        gManager.getCurrentPlayer().displayResources();

        System.out.println("\n=== Construire une armée===");

        BuildFarm farm =  new BuildFarm(gManager);

        try {
            gManager.getCurrentPlayer().act(farm);
            gManager.getCurrentPlayer().displayBuildings();
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield();
        } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
        }

        



        




    }
    
}
