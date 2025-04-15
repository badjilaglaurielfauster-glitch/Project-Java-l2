package util;




import java.util.*;


import ares.*;
import demeter.PlayerDemeter;
import util.listChooser.ListChooser;







public class GameTestA {

    public static void main(String[] args) {

        if(args.length == 0){
            System.out.println("Erreur : Pas d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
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

        


        GameManager game = null;

        if(choixJeu.equals("1")){
            PlayerAres p1 = new PlayerAres(player1,30);
            PlayerAres p2 = new PlayerAres(player2,30);
            game = new GameManager(p1, p2,TypeGame.ARES);
        }
        else {
            PlayerDemeter p1 = new PlayerDemeter(player1);
            PlayerDemeter p2 = new PlayerDemeter(player2);
            game = new GameManager(p1, p2,TypeGame.DEMETER);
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
        }
        if (args.length > 2) {
            System.out.println("Erreur : Trop d'arguments fournis. Veuillez fournir la dimension du plateau.");
            return;
        }

        if(choixJeu.equals("1")){
            try {
                System.out.println("##### Jeu Ares Bien créé #####");
                System.out.println("##### Bonne Partie #####");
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





}
}