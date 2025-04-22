package util;

import demeter.*;

import java.util.*;
public class Demeter {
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
}
