package util;

import demeter.*;

import java.util.*;
public class Demeter {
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
        for(int i=1;i<=nbJoueurs;i++){
            System.out.print("Entrez le nom du joueur "+ i+ " : ");
            String nom = scanner.nextLine();
            players.add(new PlayerDemeter(nom));

        }

        GameManager game = new GameManager(players, TypeGame.DEMETER);
        

        try {
            System.out.println("\n#####Jeu Demeter bien crée#####");
            System.out.println("#####Bonne Partie#####\n");
            System.out.println("\n");
            game.playDemeterGame(rows, col);
        } catch (Exception e) {
            // TODO: handle exception
        }








    }  
}
