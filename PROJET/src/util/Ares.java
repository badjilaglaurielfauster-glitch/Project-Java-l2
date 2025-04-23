package util;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ares.PlayerAres;
import ares.WarriorMinimumException;


public class Ares {

    public static void main(String[] args) throws CantMakeThisActionException {

        if(args.length != 3){
            System.out.println("Erreur : Veuillez fournir 3 arguments : lignes, colonnes, et nombre de joueurs");
            return;
        }

        int rows, col, nbJoueurs;

        try {
            rows = Integer.parseInt(args[0]);
            col = Integer.parseInt(args[1]);
            nbJoueurs = Integer.parseInt(args[2]);
        } catch (Exception e) {
            System.out.println("Erreur : Les arguments doivent etre des entiers.");
            return;
        }

        if(nbJoueurs<2 || nbJoueurs > 5){
            System.out.println("Erreur : Le nombre de joueurs doit être entre 2 et 5.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        List<Player> players = new ArrayList<>();
        for(int i=1; i<= nbJoueurs; i++){
            System.out.print("Entrez le nom du joueur "+ i+ " : ");
            String nom = scanner.nextLine();
            players.add(new PlayerAres(nom, 30));
        }

        GameManager game = new GameManager(players, TypeGame.ARES);
        

        try {
            System.out.println("\n##### Jeu Ares Bien créé #####");
            System.out.println("##### Bonne Partie #####\n");
            System.out.println("\n");
            System.out.println("REGLE : On ne peut construire sur une nouvelle ile que si :");
            System.out.println("- On a au moins un port dans l'ensemble des iles du joueur");
            System.out.println("- On a au moins deux batiments sur chacune des iles qu'on possede");
            game.PlayAresGame(rows, col);
            
        } catch (CantMakeThisActionException | WarriorMinimumException  e) {
            System.out.println("Erreur : "+ e.getMessage());
        }

        scanner.close();




    }
}
