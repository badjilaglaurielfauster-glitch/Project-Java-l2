package util;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ares.PlayerAres;
import ares.actionAres.Add5WarriorInStock;
import ares.actionAres.AttackNeighbor;
import ares.actionAres.BuildAdjacent;
import ares.actionAres.BuildArmy;
import ares.actionAres.BuildPortAres;
import ares.actionAres.BuySecretWeapon;
import ares.actionAres.PutWarriorInArmyInCamp;
import ares.actionAres.UpgradeArmyInCamp;


public class Livrable3ares {
    public static void main(String[] args) {

        
        Scanner scanner = new Scanner(System.in);


        

         //Initialisation des joueurs
         System.out.println("Entrez le nom du joueur 1 ");
         String player1 = scanner.nextLine();
         System.out.println("\n");
         System.out.println("Entrez le nom du joueur 2 ");
         String player2 = scanner.nextLine();
         System.out.println("\n");


         
         PlayerAres p1 = new PlayerAres(player1, 30);
         PlayerAres p2 = new PlayerAres(player2,30);
         List<Player> players = new ArrayList<>();
         players.add(p1);
         players.add(p2);

         GameManager game = new GameManager(players, TypeGame.ARES);

         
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

        


         System.out.println("=====Tour de "+game.getCurrentPlayer().getName()+"=====");
         System.out.println("\n== Tests pour les actions du jeu Demeter ==");

           System.out.println("\n=== Construire une armée===");
        BuildArmy army = new BuildArmy(game);

         try {
            game.getCurrentPlayer().act(army);
            game.getCurrentPlayer().displayBuildings();
            game.getBoard().displayYield(p1);
            game.getCurrentPlayer().displayResources();    
         } catch (CantMakeThisActionException e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         System.out.println();
         game.getBoard().display(false, players);
         System.out.println();


         System.out.println("====Faire évoluer une armée en Camp====");

         UpgradeArmyInCamp camp = new UpgradeArmyInCamp(game);

         try {
            p1.act(camp);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         System.out.println();
         game.getBoard().display(false, players);
         System.out.println();


         System.out.println("\n ==== echange de 3 ressources contre une  ===== ");

         Exchange3Ressources ech3 = new Exchange3Ressources(game);

         try {
            p1.act(ech3);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         System.out.println();
         game.getBoard().display(false, players);
         System.out.println();


         System.out.println("=====Construire un port=====");

         BuildPortAres port = new BuildPortAres(game);

         try {
            p1.act(port);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         System.out.println("\n");
         game.getBoard().displayYield(p1);
         System.out.println("\n");


         System.out.println("=====Ajouter 5 guerriers dans un batiment");

         Add5WarriorInStock stock = new Add5WarriorInStock(game);
         try {
            p1.act(stock);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         System.out.println("\n");
         game.getBoard().display(false, players);
         System.out.println("\n");

         System.out.println("=====Mettre des guerriers dans un batiment=====");
         PutWarriorInArmyInCamp warr = new PutWarriorInArmyInCamp(game);

         try {
            p1.act(warr);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         System.out.println("\n");
         game.getBoard().display(false, players);
         System.out.println("\n");



         System.out.println("=====Acheter une arme secrete=====");
         BuySecretWeapon buy = new BuySecretWeapon(game);
         try {
            p1.act(buy);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }


         System.out.println("====Construire un batiment adjacent====");

         BuildAdjacent adj = new BuildAdjacent(game);

         try {
            p1.act(adj);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         System.out.println("\n");
         game.getBoard().display(false, players);
         System.out.println("\n");


         System.out.println("####ATTAQUE####");

         AttackNeighbor attack =  new AttackNeighbor(game);

         try {
            p1.act(attack);
            p1.displayBuildings();
            game.getBoard().displayYield(p1);
            p1.displayResources();
         } catch (Exception e) {
            System.out.println("Impossible d'effectuer cette action : " + e.getMessage());
         }
         System.out.println("\n");
         game.getBoard().display(false, players);
         System.out.println("\n");


         System.out.println("####Fin des tests pour le jeu Demeter####");


        







     
    }
}


