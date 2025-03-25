package util;

import demeter.*;
import demeter.actionDemeter.*;;

public class Livrable3demeter {

    public static void main(String[] args) {

        //creation du plateau avec les valeurs fournies par les utilisateurs
        GameManager gManager = new GameManager(new PlayerDemeter("leon"), new PlayerDemeter("Daniel"));
        gManager.getBoard().trucBoard();
        gManager.getBoard().display(false);

        //Ajout des ressources
        gManager.getCurrentPlayer().addRessource(Ressources.WOOD, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.ORE, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
        gManager.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
        

        //Affiche les prix des ressources pour les joueurs
        System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
        gManager.printAllPricesBuilds();
        System.out.println("\n");


        //Affiche les ressources des joueurs
        System.out.println(gManager.getCurrentPlayer().getName() +" a");
        gManager.getCurrentPlayer().displayResources();

        //Construction de la ferme
        System.out.println(gManager.getCurrentPlayer().getName() + " veut construire une ferme \n");
        System.out.println("Ou placez la ferme ?\n");

        BuildFarm farm = new BuildFarm(gManager);

        try {
            gManager.getCurrentPlayer().act(farm);
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield();
        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
        }

        System.out.println("\n");

        //Fait evoluer une ferme en exploitation
        System.out.println("Quelle ferme voulez faire evoluer ?\n");

        UpgrateFarmInExploitation bigfarm =  new UpgrateFarmInExploitation(gManager);

        try {
            gManager.getCurrentPlayer().act(bigfarm);
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield();
        } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
        }

        System.out.println("\n");


        //Construit un port

        System.out.println(gManager.getCurrentPlayer().getName()+ " veut construire un port");
        System.out.println("Ou voulez vous installez votre port ?");

        BuildPortDemeter port = new BuildPortDemeter(gManager);

        try {
            gManager.getCurrentPlayer().act(port);
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield();
        } catch (Exception e) {
            System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
        }

        //Echange des ressources sans se servir de port 

        System.out.println("echange des ressources sans utilisation de port");

        Exchange3Ressources echange = new Exchange3Ressources(gManager);

        try {
            gManager.getCurrentPlayer().act(echange);
            gManager.getCurrentPlayer().displayResources();
            gManager.getBoard().displayYield();
        } catch (Exception e) {
            System.out.println("Impossible d'effectuer l'action : " +e.getMessage());
        }











        //Echanger 3 ressources contre une

        System.out.println();

    }
    
}
