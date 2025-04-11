package util;




import ares.*;

import ares.actionAres.*;




public class GameTestA {

    public static void main(String[] args) {
        GameManager gManager = new GameManager(new PlayerAres("Pride",30), new PlayerAres("Drake",30));
        gManager.getBoard().trucBoard();
        gManager.getBoard().display(false,gManager);
        System.out.println("\n");

        System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
        gManager.printAllPricesBuilds();
        System.out.println("\n");

        
        gManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);

        try {
            gManager.AskActionAres(gManager.getConsoleChoose());
        } catch (Exception e) {
            System.out.println("Erreur lors de l'exécution de l'action : " + e.getMessage());
        }

        gManager.getBoard().display(false, gManager);


        

/* 
        System.out.println("Tour de " + gManager.getCurrentPlayer().getName());

        System.out.println("\n== Tests pour les actions du jeu Ares ==");

        gManager.getCurrentPlayer().displayResources();


        System.out.println("\n=== Construire une armée===");
        BuildArmy army = new BuildArmy(gManager);
        try {
            System.out.println("Exécution de l'action BuildArmy...");
            gManager.getCurrentPlayer().act(army);
            gManager.getCurrentPlayer().displayBuildings();
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield(gManager.getCurrentPlayer());
        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur inconnue : " + e.getMessage());
        }
        
/* 
        System.out.println("\n=== Faire Evoluer une armée ===");

        UpgradeArmyInCamp camp = new UpgradeArmyInCamp(gManager);
        

        try {
            
            gManager.getCurrentPlayer().act(camp);
           gManager.getCurrentPlayer().displayBuildings();
           gManager.getCurrentPlayer().displayResources();
           gManager.getBoard().displayYield(gManager.getCurrentPlayer());

            
        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'executer l'action :"+ e.getMessage());
            
        }

        

        System.out.println("\n=== Ajouter 5 guerriers a un stock ===");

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




        System.out.println("\n=== ACHAT DE L ARME SECRETE (automatisé) ===");

        BuySecretWeapon weapon = new BuySecretWeapon(gManager);
        
        try{
            gManager.getCurrentPlayer().act(weapon);
            System.out.println("vous avez acheté l'arme secrete");

        } 
        catch(CantMakeThisActionException e){
            System.out.println(e.getMessage());
        } 


        

        AttackNeighbor attack = new AttackNeighbor(gManager);

        try{
            gManager.swapPlayer();

            System.out.println("\n=== CHANGEMENT DE TOUR  ===");

            System.out.println("\n=== AU TOUR DE DRAKE DE POSER UN CAMP (preferablement une case adjacente au camp de drake pour pouvoir tester l'attaque)  ===");
            ((PlayerAres)gManager.getCurrentPlayer()).addWarrior(15);
            ((PlayerAres)gManager.getCurrentPlayer()).addRessource(Ressources.ORE, 10);
            ((PlayerAres)gManager.getCurrentPlayer()).addRessource(Ressources.WHEAT, 10);
            ((PlayerAres)gManager.getCurrentPlayer()).addRessource(Ressources.WOOD, 10);
            ((PlayerAres)gManager.getCurrentPlayer()).addRessource(Ressources.SHEEP, 10);
            ((PlayerAres)gManager.getOtherPlayer()).addWarrior(15);
            ((PlayerAres)gManager.getOtherPlayer()).addRessource(Ressources.ORE, 10);
            ((PlayerAres)gManager.getOtherPlayer()).addRessource(Ressources.WHEAT, 10);
            ((PlayerAres)gManager.getOtherPlayer()).addRessource(Ressources.WOOD, 10);
            ((PlayerAres)gManager.getOtherPlayer()).addRessource(Ressources.SHEEP, 10);

            gManager.swapPlayer();
            BuildAdjacent build = new BuildAdjacent(gManager);


            gManager.getCurrentPlayer().act(build);
            System.out.println("ATTAQUE");
            gManager.swapPlayer();

            System.out.println("\n=== CHANGEMENT DE TOUR  ===");
            System.out.println("\n =======ATTAQUE DE LA PART DE PRIDE ======== ");

            
            gManager.getCurrentPlayer().act(attack);

            

        } 
        catch(CantMakeThisActionException e){
            System.out.println(e.getMessage());
        } 

*/
        
        




        

       

        




        
    }}
