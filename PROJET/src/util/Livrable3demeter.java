package util;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import demeter.PlayerDemeter;
import demeter.actionDemeter.BuildFarm;
import demeter.actionDemeter.BuildPortDemeter;
import demeter.actionDemeter.BuyRobber;
import demeter.actionDemeter.ExchangeRessourcesViaPort;
import demeter.actionDemeter.PlayRobber;
import demeter.actionDemeter.UpgrateFarmInExploitation;



public class Livrable3demeter {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

         //Initialisation des joueurs
         System.out.println("Entrez le nom du joueur 1 ");
         String player1 = scanner.nextLine();
         System.out.println("\n");
         System.out.println("Entrez le nom du joueur 2 ");
         String player2 = scanner.nextLine();
         System.out.println("\n");


         
         PlayerDemeter p1 = new PlayerDemeter(player1);
         PlayerDemeter p2 = new PlayerDemeter(player2);
         List<Player> players = new ArrayList<>();
         players.add(p1);
         players.add(p2);

         GameManager game = new GameManager(players, TypeGame.DEMETER);



        if(args.length == 0){
            System.out.println("Erreur : Pas d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }
        if(args.length == 1){
            int rows = Integer.parseInt(args[0]);
            int columns = rows;
            if(rows<10 ){
                System.out.println("Erreur : La dimension du plateau doit être entre 10 et 20.");
                return;
            }
            game.buildBoard(rows, columns);
        }
        if (args.length == 2) {
            int rows = Integer.parseInt(args[0]);
            int columns = Integer.parseInt(args[1]);
            if(rows<10 || columns<10 ){
                System.out.println("Erreur : La dimension du plateau doit être entre 10 et 20.");
                return;
            }
            game.buildBoard(rows, columns);
        }
        if (args.length > 2) {
            System.out.println("Erreur : Trop d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }

        


         game.getBoard().trucBoard();
         game.getBoard().display(false, players);
         game.DetectAllIslands();
         for (Integer NumeroIle : game.getDetectedIslands().keySet()){
             System.out.print(NumeroIle);
             for (Island ile : game.getDetectedIslands().get(NumeroIle)){
                 System.out.print("("+ ile.getPosition().getX()+"," + ile.getPosition().getY()+")");
             }
         }
         System.out.println("\n");
 
         System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
         game.printAllPricesBuilds();
         System.out.println("\n");

         game.getCurrentPlayer().addRessource(Ressources.WOOD, 10);
         game.getCurrentPlayer().addRessource(Ressources.WHEAT, 10);
         game.getCurrentPlayer().addRessource(Ressources.SHEEP, 10);
         game.getCurrentPlayer().addRessource(Ressources.ORE, 10);

        


         System.out.println("=====Tour de "+game.getCurrentPlayer().getName()+"====");
         System.out.println("\n== Tests pour les actions du jeu Ares ==");

         game.getCurrentPlayer().displayResources();

         System.out.println("\n=== Construire une ferme===");
         BuildFarm farm = new BuildFarm(game);

         try {
            game.getCurrentPlayer().act(farm);
            game.getCurrentPlayer().displayBuildings();
            game.getBoard().displayYield(p1);
            game.getCurrentPlayer().displayResources();    
         } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         game.getBoard().display(false, players);


         System.out.println("====Faire évoluer une ferme en Exploitation====");

         UpgrateFarmInExploitation bigFarm = new UpgrateFarmInExploitation(game);

         try {
            p1.act(bigFarm);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         game.getBoard().display(false, players);


         System.out.println("\n ==== echange de 3 ressources contre une  ===== ");

         Exchange3Ressources ech3 = new Exchange3Ressources(game);

         try {
            p1.act(ech3);
            p1.displayBuildings();
            game.getBoard().displayYield(p2);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }

         game.getBoard().display(false, players);


         System.out.println("=====Construire un port=====");

         BuildPortDemeter port = new BuildPortDemeter(game);

         try {
            p1.act(port);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         System.out.println("\n");
         game.getBoard().display(false, players);
         System.out.println("\n");

         System.out.println("=====Echanger avec un port=====");

         ExchangeRessourcesViaPort echport = new ExchangeRessourcesViaPort(game);

         try {
            p1.act(echport);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         
         System.out.println("\n");
         game.getBoard().display(false, players);
         System.out.println("\n");


         System.out.println("=====Achat et utilisation d'un voleur=====");

         BuyRobber robb = new BuyRobber(game);
         PlayRobber playrob = new PlayRobber(game);

         try {
            p1.act(robb);
            p1.act(playrob);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }

         System.out.println("\n");
         game.getBoard().display(false, players);
         System.out.println("\n");

         System.out.println("######Fin des tests pour le jeu Demeter######");

         scanner.close();


        }

    }




 
 
        

