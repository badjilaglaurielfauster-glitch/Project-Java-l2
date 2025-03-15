package util;




import ares.*;
import ares.actionAres.*;



public class GameMain {

    public static void main(String[] args) {
        GameManager gManager = new GameManager(new PlayerAres("Pride",30), new PlayerAres("Drake",30));
        gManager.getBoard().trucBoard();
        gManager.getBoard().display(true);
        System.out.println("\n");

        System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
        gManager.printAllPricesBuilds();
        System.out.println("\n");

        System.out.println("Tour de " + gManager.getCurrentPlayer().getName());

        System.out.println("\n== Tests pour les actions ==");

        gManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);
        


        gManager.getCurrentPlayer().displayResources();


        System.out.println("\n=== Construire une armée===");
        BuildArmy army = new BuildArmy(gManager);
        try {
            System.out.println("Exécution de l'action BuildArmy...");
            gManager.getCurrentPlayer().act(army);
            gManager.getCurrentPlayer().displayBuildings();
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield();

          
            
        } catch (CantMakeThisActionException e) {
            System.out.println("Exception capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inconnue : " + e.getMessage());
        }
        

        




        System.out.println("\n=== Faire Evoluer une armée ===");

        UpgradeArmyInCamp camp = new UpgradeArmyInCamp(gManager);
        

        try {
            
            gManager.getCurrentPlayer().act(camp);
           gManager.getCurrentPlayer().displayBuildings();
           gManager.getCurrentPlayer().displayResources();
           gManager.getBoard().displayYield();

            
        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'executer l'action :"+ e.getMessage());
            
        }

        gManager.swapPlayer();
        
        gManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);
        

        


        System.out.println("Tour de " + gManager.getCurrentPlayer().getName());

        System.out.println("\n=== Ajouter des guerriers a un stock ===");

        Add5WarriorInStock add = new Add5WarriorInStock(gManager);



        try {
            gManager.getCurrentPlayer().act(add);
            gManager.getCurrentPlayer().displayBuildings();
            gManager.getCurrentPlayer().displayResources();
            
            System.out.println(gManager.getCurrentPlayer().getName() + " has " + ((PlayerAres) gManager.getCurrentPlayer()).getWarrior());
            
        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
        }


        System.out.println("\n=== Construire un port ===");

        BuildPortAres portA = new BuildPortAres(gManager);

        try {
            gManager.getCurrentPlayer().act(portA);
            gManager.getCurrentPlayer().displayBuildings();
            gManager.getCurrentPlayer().displayResources();

        } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
        }


        
        System.out.println("\n=== Construire une armée===");
        BuildArmy army2 = new BuildArmy(gManager);
        try {
            System.out.println("Exécution de l'action BuildArmy...");
            gManager.getCurrentPlayer().act(army2);
            gManager.getCurrentPlayer().displayBuildings();
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield();

          
            
        } catch (CantMakeThisActionException e) {
            System.out.println("Exception capturée : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inconnue : " + e.getMessage());
        }
        



        System.out.println("\n=== Ajout des guerriers dans un batiment ===");

        PutWarriorInArmyInCamp ajout = new PutWarriorInArmyInCamp(gManager);

        try {
            gManager.getCurrentPlayer().act(ajout);
            gManager.getCurrentPlayer().displayBuildings();
            gManager.getCurrentPlayer().displayResources();
            System.out.println("ses batiments ont :");
            for(Building b : gManager.getCurrentPlayer().getBuildings()){
                System.out.println(b.getDimension() + "guerriers");
            }

        } catch (Exception e) {
           System.out.println("ImImpossible d'effectuer cette action : 8" + e.getMessage());
        }





        

       

        




        
    }}
