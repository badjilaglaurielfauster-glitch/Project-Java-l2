package util;

<<<<<<< HEAD


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import demeter.*;


public class Demeter {

    public static void main(String[] args) throws CantMakeThisActionException {

         if(args.length == 0){
=======
import demeter.*;

import java.util.*;
public class Demeter {
    public static void main(String[] args) throws CantMakeThisActionException {

        if(args.length == 0){
>>>>>>> 3ab5616916a65187b531d82db5d4213bf97b2ef3
            System.out.println("Erreur : Pas d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
<<<<<<< HEAD
        //Choix du jeu
        System.out.println("Choisissez le jeu : ");
        System.out.println("1. Ares");
        System.out.println("2. Demeter");
        System.out.print("Entrez votre choix (1 ou 2) : ");

        String choixJeu = scanner.nextLine();
        System.out.println("\n");

        if (!choixJeu.equals("1") && !choixJeu.equals("2")) {
            System.out.println("Erreur : Jeu non reconnu. Pourquoi tu fais ça ah.");
            scanner.close();
            return;
        }




        //Initialisation des joueurs
        System.out.println("Entrez le nom du joueur 1 ");
        String player1 = scanner.nextLine();
        System.out.println("\n");
        System.out.println("Entrez le nom du joueur 2 ");
        String player2 = scanner.nextLine();
        System.out.println("\n");

        List<Player> players = new ArrayList<>();

        


        GameManager game = null;

        if(choixJeu.equals("1")){
            PlayerAres p1 = new PlayerAres(player1,30);
            PlayerAres p2 = new PlayerAres(player2,30);
            players.add(p1);
            players.add(p2);
            game = new GameManager(players,TypeGame.ARES);
        }
        else {
            PlayerDemeter p1 = new PlayerDemeter(player1);
            PlayerDemeter p2 = new PlayerDemeter(player2);
            players.add(p1);
            players.add(p2);
            game = new GameManager(players,TypeGame.DEMETER);
        }
       

        //Initialisation du plateau

       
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
=======
       
        //Taille du plateau via argments

        int rows = 0;
        int col = 0;

        
        if(args.length == 1){
            rows = Integer.parseInt(args[0]);
            col = rows;
            
        }
        if (args.length == 2) {
            rows = Integer.parseInt(args[0]);
            col= Integer.parseInt(args[1]);   
            
>>>>>>> 3ab5616916a65187b531d82db5d4213bf97b2ef3
        }
        if (args.length > 2) {
            System.out.println("Erreur : Trop d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }

<<<<<<< HEAD
        if(choixJeu.equals("1")){
            try {
                System.out.println("##### Jeu Ares Bien créé #####");
                System.out.println("##### Bonne Partie #####");
                System.out.println("\n");
                game.PlayAresGame(game.getBoard().getRows(), game.getBoard().getColumns());
            } catch (WarriorMinimumException | CantMakeThisActionException e) {
                // TODO Auto-generated catch block
                e.printStackTrace();
            }
        }
        else if(choixJeu.equals("2")){
            System.out.println("##### Jeu DEMETER Bien créé #####");
                System.out.println("##### Bonne Partie #####");
            game.playDemeterGame(game.getBoard().getRows(), game.getBoard().getColumns());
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
=======
        if(rows < 10 || col < 10 || rows > 20 || col > 20){
            System.out.println("Erreur : La dimension du plateau doit être entre 10 et 20.");
            return;
        }

        int nbJoueurs = 0;
        while (nbJoueurs < 2 || nbJoueurs > 5) {
            System.out.print("Combien de joueurs ? (entre 2 et 5) : ");
            try {
                nbJoueurs = Integer.parseInt(scanner.nextLine());
                if (nbJoueurs < 2 || nbJoueurs > 5) {
                    System.out.println("Erreur : nombre de joueurs invalide.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Erreur : entrez un nombre valide.");
            }
        }


        List<Player> players = new ArrayList<>();
        for (int i = 1; i <= nbJoueurs; i++) {
            System.out.print("Entrez le nom du joueur " + i + " : ");
            String nom = scanner.nextLine();
            players.add(new PlayerDemeter(nom));
        }

        GameManager game = new GameManager(players,TypeGame.DEMETER);
        game.buildBoard(rows, col);

        System.out.println("\n##### Jeu Demeter Bien créé #####");
        System.out.println("##### Bonne Partie #####\n");
        try {
            game.playDemeterGame(rows, col);
        } 
        catch (Exception e) {
                // TODO: handle exception
            e.printStackTrace();
        }
        scanner.close();
    }  
>>>>>>> 3ab5616916a65187b531d82db5d4213bf97b2ef3
}
