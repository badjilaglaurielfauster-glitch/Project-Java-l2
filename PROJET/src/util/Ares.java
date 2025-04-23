<<<<<<< HEAD
package util;




import java.util.*;


import ares.*;
import demeter.PlayerDemeter;








public class Ares {

    public static void main(String[] args) throws CantMakeThisActionException {

        if(args.length == 0){
            System.out.println("Erreur : Pas d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
       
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
            
        }
        if (args.length > 2) {
            System.out.println("Erreur : Trop d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }

        if(rows < 10 || col < 10 || rows > 20 || col > 20){
            System.out.println("Erreur : La dimension du plateau doit être entre 10 et 20.");
            return;
        }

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

            if (choixJeu.equals("1")) {
                players.add(new PlayerAres(nom, 30));
            } else {
                players.add(new PlayerDemeter(nom));
            }
        }

         
         GameManager game = new GameManager(players, choixJeu.equals("1") ? TypeGame.ARES : TypeGame.DEMETER);
         game.buildBoard(rows, col);
 
         
         if(choixJeu.equals("1")){
             try {
                 System.out.println("\n##### Jeu Ares Bien créé #####");
                 System.out.println("##### Bonne Partie #####\n");
                 System.out.println("\n");
                 System.out.println("REGLE : On ne peut construire sur une nouvelle ile que si :");
                 System.out.println("- On a au moins un port dans l'ensemble des iles du joueur");
                 System.out.println("- On a au moins deux batiments sur chacune des iles qu'on possede");
                 game.PlayAresGame(rows, col);
             } catch (WarriorMinimumException | CantMakeThisActionException e) {
                 e.printStackTrace();
             }
         } else {
             System.out.println("\n##### Jeu Demeter Bien créé #####");
             System.out.println("##### Bonne Partie #####\n");
             try {
                game.playDemeterGame(rows, col);
             } catch (Exception e) {
                // TODO: handle exception
                e.printStackTrace();
             }
             
         }
 
         scanner.close();
     }
    }











      




        
=======
package util;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ares.PlayerAres;
import ares.WarriorMinimumException;

public class Ares {

    public static void main(String[] args) throws CantMakeThisActionException {
    if(args.length == 0){
            System.out.println("Erreur : Pas d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
       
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
            
        }
        if (args.length > 2) {
            System.out.println("Erreur : Trop d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }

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

            players.add(new PlayerAres(nom, 30));



        }

        GameManager game = new GameManager(players, TypeGame.ARES);
        game.buildBoard(rows, col);

        try {
            System.out.println("\n##### Jeu Ares Bien créé #####");
            System.out.println("##### Bonne Partie #####\n");
            System.out.println("\n");
            System.out.println("REGLE : On ne peut construire sur une nouvelle ile que si :");
            System.out.println("- On a au moins un port dans l'ensemble des iles du joueur");
            System.out.println("- On a au moins deux batiments sur chacune des iles qu'on possede");
            game.PlayAresGame(rows, col);
            } 
            
            catch (WarriorMinimumException | CantMakeThisActionException e) {
                e.printStackTrace();
        }
        scanner.close();

    }
}
>>>>>>> 3ab5616916a65187b531d82db5d4213bf97b2ef3
