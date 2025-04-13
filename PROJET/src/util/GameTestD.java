package util;

import demeter.actionDemeter.*;
import util.listChooser.ListChooser;
import demeter.*;


public class GameTestD {

    public static void main(String[] args) {

        GameManager gManager = new GameManager(new PlayerDemeter("Doppelganger"), new PlayerDemeter("Adidas"),TypeGame.DEMETER);
        if (args.length == 0) {
            System.out.println("Error: No arguments provided. Please provide the dimension of the board.");
            return;
        }

        if(args.length == 1){
            int rows = Integer.parseInt(args[0]);
            int columns = rows;
            if(rows<10 ){
                System.out.println("Error: The dimension of the board must be between 10 and 20.");
                return;
            }
            gManager.buildBoard(rows, columns);
            //gManager.playDemeterGame(rows,columns);
            
        }

        if (args.length == 2) {
            int rows = Integer.parseInt(args[0]);
            int columns = Integer.parseInt(args[1]);
            if(rows<10 || columns<10 ){
                System.out.println("Error: The dimension of the board must be between 10 and 20.");
                return;
            }
            gManager.buildBoard(rows, columns);
            //gManager.playDemeterGame(rows,columns);
        }
        if (args.length > 2) {
            System.out.println("Error: Too many arguments provided. Please provide the dimension of the board.");
            return;
        }
        ListChooser console = gManager.getConsoleChoose();
        gManager.getBoard().trucBoard();
        gManager.getBoard().display(false,gManager);
        
        System.out.println("\n");

        int n=0;

        while (n<8){

            try {
           
           
                gManager.AskActionDemeter(console);
            } catch (CantMakeThisActionException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
            n++;

        }

       


        
        
        
        
        /*gManager.getBoard().trucBoard();
        gManager.getBoard().display(false,gManager);
        System.out.println("\n");

        System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
        gManager.printAllPricesBuilds();
        System.out.println("\n");

        
        gManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);
        gManager.getOtherPlayer().addRessource(Ressources.WOOD, 10);
        gManager.getOtherPlayer().addRessource(Ressources.WHEAT, 10);
        gManager.getOtherPlayer().addRessource(Ressources.ORE, 10);
        gManager.getOtherPlayer().addRessource(Ressources.SHEEP, 10);


        System.out.println("Tour de " + gManager.getCurrentPlayer().getName());

        System.out.println("\n== Tests pour les actions du jeu Demeter ==");

        gManager.getCurrentPlayer().displayResources();

        System.out.println("\n=== Construire une FERME ===");

        BuildFarm farm =  new BuildFarm(gManager);

        try {
            gManager.getCurrentPlayer().act(farm);
            gManager.getCurrentPlayer().displayBuildings();
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield(gManager.getCurrentPlayer());

        } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
        }


        System.out.println("\n===Faire évoluer la ferme en Exploitation ===");

        UpgrateFarmInExploitation bigFarm = new UpgrateFarmInExploitation(gManager);

        try {
            gManager.getCurrentPlayer().act(bigFarm);
            System.out.println("\n");
            gManager.getCurrentPlayer().displayBuildings();
            System.out.println("\n");
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield(gManager.getCurrentPlayer());

        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer l'action :" +e.getMessage());
        }
        gManager.getBoard().display(true,gManager);


        System.out.println("\n=== Construire un Port ===");

        BuildPortDemeter port = new BuildPortDemeter(gManager);

        try {
            gManager.getCurrentPlayer().act(port);
            System.out.println("\n");
            gManager.getCurrentPlayer().displayBuildings();
            System.out.println("\n");
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield(gManager.getCurrentPlayer());

        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer cette action : " +e.getMessage() );
        }
        gManager.getBoard().display(true,gManager);

        System.out.println("\n==== Echanger des ressources sans port ====");

        Exchange3Ressources echange = new Exchange3Ressources(gManager);

        try {
            gManager.getCurrentPlayer().act(echange);
            System.out.println("\n");
            gManager.getCurrentPlayer().displayBuildings();
            System.out.println("\n");
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield(gManager.getCurrentPlayer());

        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer cette action : " +e.getMessage() );
        }


        System.out.println("\n==== Echanger 2 ressources avec un port ====");

        ExchangeRessourcesViaPort echangeport = new ExchangeRessourcesViaPort(gManager);

        try {
            gManager.getCurrentPlayer().act(echangeport);
            System.out.println("\n");
            gManager.getCurrentPlayer().displayBuildings();
            System.out.println("\n");
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield(gManager.getCurrentPlayer());

        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer cette action : " +e.getMessage() );
        }

        System.out.println("\n");


         //Achat du voleur
         System.out.println("====Achat d'un voleur====");

         BuyRobber rob = new BuyRobber(gManager);
         PlayRobber play = new PlayRobber(gManager);
 
         try {
             gManager.getCurrentPlayer().act(rob);
             gManager.getCurrentPlayer().displayResources();
             System.out.println("Voleur acheté avec succes !");
             System.out.println("\n");
             gManager.getCurrentPlayer().act(play);
             gManager.getCurrentPlayer().displayResources();
             System.out.println("\n");
         } catch (Exception e) {
             System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
         }
 
    

    }*/
    
}
}
