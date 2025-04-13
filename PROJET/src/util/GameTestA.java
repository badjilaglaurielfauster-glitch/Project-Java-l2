package util;




import ares.*;






public class GameTestA {

    public static void main(String[] args) {

        GameManager gManager = new GameManager(new PlayerAres("Pride",30), new PlayerAres("Drake",30),TypeGame.ARES);

        // Recuperer les arguments de la ligne de commande
        // args[0] = nombre de lignes
        // args[1] = nombre de colonnes
        if (args.length == 0) {
            System.out.println("Error: No arguments provided. Please provide the dimension of the board.");
            return;
        }

        if(args.length == 1){
            int rows = Integer.parseInt(args[0]);
            int columns = rows;
            if(rows<10 ){
                System.out.println("Error: The dimension of the board must be between 10 and 20.");
                return;
            }
            gManager.buildBoard(rows, columns);
            
        }

        if (args.length == 2) {
            int rows = Integer.parseInt(args[0]);
            int columns = Integer.parseInt(args[1]);
            if(rows<10 || columns<10 ){
                System.out.println("Error: The dimension of the board must be between 10 and 20.");
                return;
            }
            gManager.buildBoard(rows, columns);
        }
        if (args.length > 2) {
            System.out.println("Error: Too many arguments provided. Please provide the dimension of the board.");
            return;
        }

        //initialisation de la partie
        
        gManager.getBoard().trucBoard();
        gManager.DetectAllIslands();
        System.out.println(gManager.getDetectedIslands().size() + " îles détectées sur le plateau.");
        PlayerAres player1 = (PlayerAres) gManager.getCurrentPlayer();
        PlayerAres player2 = (PlayerAres) gManager.getOtherPlayer();
        gManager.giveObjectiveToPlayers();
        System.out.println("\n");

        System.out.println("=== OBJECTIF DES JOUEURS ===");
        System.out.println(player1.getName() + " : " + player1.getObjective().getDescription());
        System.out.println(player2.getName() + " : " + player2.getObjective().getDescription());
        System.out.println("\n");
        gManager.getBoard().display(false,gManager);
        System.out.println("\n");

        try {

            gManager.Initializes();
            System.out.println("les buildings de " + player1.getName() + " sont : ");
            player1.displayBuildings();
            System.out.println("\n");
            System.out.println("les buildings de " + player2.getName() + " sont : ");
            player2.displayBuildings();
            System.out.println("\n");
        } catch (WarriorMinimumException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }


        System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
        gManager.printAllPricesBuilds();
        System.out.println("\n");

        int n=1;


        while(!player1.isObjectiveAccomplished(gManager) && !(player2.isObjectiveAccomplished(gManager))){

            System.out.println("### TOUR "+n+" ###");

            System.out.println("\n");
            System.out.println("####### Recolte #######");
            System.out.println("\n");

            System.out.println("=== Ressources du joueur " + player1.getName() + " ===");
            gManager.getBoard().displayYield(player1); 
            player1.displayResources();
            System.out.println("\n");

            System.out.println("=== Ressources du joueur " + player2.getName() + " ===");
            gManager.getBoard().displayYield(player2);
            player2.displayResources();
            System.out.println("\n");

            System.out.println("### " + gManager.getCurrentPlayer().getName().toUpperCase() + " J O U E ###");
            System.out.println("\n");

            gManager.getBoard().display(false, gManager);
            System.out.println("\n");

            
        try {
            gManager.AskActionAres(gManager.getConsoleChoose());
        } catch (Exception e) {
            System.out.println("Erreur lors de l'exécution de l'action : " + e.getMessage());
        }

        

        n++;
        gManager.swapPlayer();

         
        }



        
        System.out.println("=== FIN DE LA PARTIE ===");
        System.out.println("Le joueur " + gManager.getCurrentPlayer().getName() + " a gagné !");
        System.out.println("L'objectif de " + gManager.getCurrentPlayer().getName() + " était : " + ((PlayerAres)gManager.getCurrentPlayer()).getObjective().getDescription());
        System.out.println("le joueur " + gManager.getOtherPlayer().getName() + " a perdu !");

        




        
    }}
