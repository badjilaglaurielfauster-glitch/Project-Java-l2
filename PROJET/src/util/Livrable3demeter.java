package util;

import demeter.*;
import demeter.actionDemeter.*;;

public class Livrable3demeter {

    public static void main(String[] args) {

        //creation du plateau avec les valeurs fournies par les utilisateurs
        GameManager gManager = new GameManager(new PlayerDemeter("leon"), new PlayerDemeter("Daniel"),TypeGame.DEMETER);
        gManager.getBoard().trucBoard();
        gManager.getBoard().display(false,gManager);

        //Ajout des ressources
        gManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        gManager.getOtherPlayer().addRessource(Ressources.WOOD, 10);
        

        //Affiche les prix des ressources pour les joueurs
        System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
        gManager.printAllPricesBuilds();
        System.out.println("\n");


        //Affiche les ressources des joueurs
        System.out.println(gManager.getCurrentPlayer().getName() +" a");
        gManager.getCurrentPlayer().displayResources();
        System.out.println("\n");


        //Construction de la ferme
        int tentative =0;
        boolean BuildFarm = false;



        while (tentative<2 && !BuildFarm){

            System.out.println(gManager.getCurrentPlayer().getName() + " veut construire une ferme ");
            System.out.println("Ou placez la ferme ?\n");
    
            BuildFarm farm = new BuildFarm(gManager);

            try {
                gManager.getCurrentPlayer().act(farm);
                System.out.println("\n");
                gManager.getCurrentPlayer().displayResources();
                BuildFarm =true;
                System.out.println("\n");
            } catch (CantMakeThisActionException e) {
                System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
                tentative++;
            }
        }
        gManager.getBoard().display(false,gManager);

        if(!BuildFarm){
            System.out.println("Le joueur a échoué à construire l'armée après deux tentatives.");
        }
        else{

            //Fait evoluer une ferme en exploitation
        System.out.println("Quelle ferme voulez faire evoluer ?\n");

        UpgrateFarmInExploitation bigfarm =  new UpgrateFarmInExploitation(gManager);

        try {
            gManager.getCurrentPlayer().act(bigfarm);
            gManager.getCurrentPlayer().displayResources();
         
        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
        }

        System.out.println("\n");



        }
        gManager.getBoard().display(false,gManager);
        
       


        System.out.println("\n");

        
        //Construit un port

        System.out.println(gManager.getCurrentPlayer().getName()+ " veut construire un port");
        System.out.println("Ou voulez vous installez votre port ?");

        BuildPortDemeter port = new BuildPortDemeter(gManager);

        try {
            gManager.getCurrentPlayer().act(port);
            gManager.getCurrentPlayer().displayResources();
            System.out.println("\n");
        } catch (Exception e) {
            System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
        }

        gManager.getBoard().display(false,gManager);
        System.out.println("\n");

        //Echange des ressources sans se servir de port 

        System.out.println("echange des ressources sans utilisation de port");

        Exchange3Ressources echange = new Exchange3Ressources(gManager);

        try {
            gManager.getCurrentPlayer().act(echange);
            gManager.getCurrentPlayer().displayResources();
            System.out.println("\n");
        } catch (Exception e) {
            System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
        }

        System.out.println("\n");


        //Echanger avec un port

        System.out.println("Choisis une ressource a échanger : ");
        Exchange3Ressources echange2 = new Exchange3Ressources(gManager);

        try {
            gManager.getCurrentPlayer().act(echange2);
            gManager.getCurrentPlayer().displayResources();
            System.out.println("\n");
        } catch (Exception e) {
            System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
        }

        System.out.println("\n");


        //Achat du voleur
        System.out.println("Achat d'un voleur");

        BuyRobber rob = new BuyRobber(gManager);
        PlayRobber play = new PlayRobber(gManager);

        try {
            gManager.getCurrentPlayer().act(rob);
            gManager.getCurrentPlayer().displayResources();
            System.out.println("Voleur acheté avec succes !");
            System.out.println("\n");
            gManager.getCurrentPlayer().act(play);
            gManager.getCurrentPlayer().displayResources();
        } catch (Exception e) {
            System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
        }

        gManager.getBoard().display(false,gManager);









        //Echanger 3 ressources contre une

        System.out.println();

    }
    
}
