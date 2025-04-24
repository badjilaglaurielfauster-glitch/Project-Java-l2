package util;


import java.util.*;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import ares.actionAres.*;
import ares.buildingAres.Army;
import util.listChooser.*;
import demeter.PlayerDemeter;
import demeter.actionDemeter.*;
import demeter.buildingDemeter.Exploitation;
import demeter.buildingDemeter.Farm;
import ares.objective.*;





public class GameManager {

    //Juste pour tester les actions dans ares
    protected List<Player> players;
    protected int currentPlayerindex;
    protected Player currPlayer;
    //Pour les tests
   
    protected Board Board;
    protected int Robber; 
    protected ListChooser console;
    protected ListChooser random;
    protected HashMap<Integer,ArrayList<Island>> detectedIsland;
    protected ArrayList<Objective> allObjectives;
    protected TypeGame gameType;


    public GameManager(List<Player> players, TypeGame gameType){
        this.players = players;
        this.currentPlayerindex = 0;
        this.currPlayer = this.players.get(currentPlayerindex);
        this.Robber = 2;
        this.console = new ConsoleListChooser();
        this.random = new RandomListChooser();
        this.gameType = gameType;
        this.detectedIsland = new HashMap<>();
        this.allObjectives = new ArrayList<>();
        this.allObjectives.add(new IslandConquestObjective());
        this.allObjectives.add(new TileConquestObjective(11));
        this.allObjectives.add(new WarriorCountObjective(55));
        this.Board = null;

        }


        //Nouveau constructeur uniquement pur les methodes de tests
        public GameManager(Player player1, Player player2, Board board, TypeGame gameType){ 
            this.players =  new ArrayList<>();
            this.players.add(player1);
            this.players.add(player2);
            this.currentPlayerindex = 0;
            this.currPlayer = this.players.get(currentPlayerindex);
            this.Robber = 2;
            this.Board = board;
            this.detectedIsland = new HashMap<>();
            this.gameType = gameType;
        }


        /**Build the Board thanks to the value given in the terminal
         * @param rows the number of rows
         * @param columns the number of columns
         */
        public void buildBoard(int rows, int columns){
            this.Board = new Board(rows, columns);

        }

    

   


    
    /*
     * Give the current player
     * @return the current player
     */
    public Player getCurrentPlayer () {

        return this.currPlayer;
    }

    /**return the console listChooser
     * @return the console listChooser
     */
    public ListChooser getConsoleChoose(){
        return this.console;
    }


    /**return the random listChooser
     * @return the random listChooser
     */
    public ListChooser getRandomChoose(){
        return this.random;
    }

    /**modify the listchooser
     * @param list the listChooser
     */
    public void setListChooser(ListChooser list){
        this.console = list;
    }


    /**return the list of other players execpt the current player
     * @return the list of players execpt the current player
     */
    public List<Player> getOtherPlayers(){
        List<Player> others = new ArrayList<>(this.players);
        others.remove(this.currPlayer);
        return others;
    }


    /**return randomnly another player for the rest of game
     * @return a player choosen randomnly
     */
    public Player getRandomOtherPlayer(){
        List<Player> others = this.getOtherPlayers();
        Collections.shuffle(others);
        return others.get(0);
    }


    /**return the player choosen by the user
     * @param list the listchooser
     * @return the player choosen by the user
     */
    public Player choosePlayer(ListChooser list){
        List<Player> otherPlayers = this.getOtherPlayers();
        for(int i=0;i<otherPlayers.size();i++){
            System.out.println((i+1)+". - "+otherPlayers.get(i).getName());
        }
        return list.choose("Choisissez un Joueur :", otherPlayers);
    }





    /*
     * swaps the current player
     */
    public void swapPlayer(){
       this.currentPlayerindex = (this.currentPlayerindex+1)% this.players.size();
       this.currPlayer = this.players.get(currentPlayerindex);
    }

    /**
     * provide the Board
     * @return the Board 
     */
    public Board getBoard(){
        return this.Board;
    }


    /**
     * prints out a serie of information regarding the cost of each building
     */
    public void printAllPricesBuilds(){

        System.out.println("Port, cost -> Sheep:2 Wood:1");
        System.out.println("farm, cost -> Ore:1 Wood:1");
        System.out.println("big farm, cost -> Wood:2 Wheat:1 Sheep:1");
        System.out.println("camp, cost -> Ore:3 Wood:2");


    }

    /**
     * sets a building at a wanted position in the board
     * @param building the building
     * @param x abciss
     * @param y ordonee
     * @throws CantMakeThisActionException if the building placement does not follow game rules
     * 
     */
    public void setBuildingAtPosition(Building building,int x,int y) throws CantMakeThisActionException{
        
        
        /*if (this.Board.getIslandAtPostion(x, y).getType().equals("SeaTile") ){
            
            if( !building.getType().equals("Port")){
            System.out.println("le batiment ne peut pas etre placé sur un tile sea ");
            throw new CantPutBuildingAtThisPosition("le batiment ne peut pas etre placé sur un tile sea ");
            }
            else {
                boolean Trouve = false;
                for (Direction dir : Direction.values()){
                    try{
                        if(!(this.Board.getIslandAtPostion(x+dir.getDirX(), y+dir.getDirY()).getType().equals("SeaTile"))){
                            this.Board.setBuildingAtPosition(building, dir.getDirX(), dir.getDirY());
                            System.out.println(building.getType() + "has been set on "+ this.Board.getIslandAtPostion(x, y).getType() +"("+x+","+y+")");
                            Trouve = true;
                            break;
                        }
                    }
                    catch (ArrayIndexOutOfBoundsException e){

                    }
                }
                if (!Trouve) {
                    System.out.println("le port n'a pas de tile terrestre a proximité");
                    throw new CantPutBuildingAtThisPosition("le port n'a pas de tile terrestre a proximité");

                    
                }


            }

        }
        else{
            if(!building.getType().equals("Port")){
                this.Board.setBuildingAtPosition(building, x, y);
                System.out.println(building.getType() + "has been set on "+ this.Board.getIslandAtPostion(x, y).getType().substring(0, 1) +"("+x+","+y+")");
            }
            else{
                System.out.println("you cant put terrestrial building on Sea");
                throw new CantPutBuildingAtThisPosition("you cant put terrestrial building on Sea");
            }
            
        }*/
            
       Island island = this.Board.getIslandAtPostion(x, y);
        
       if (building.getType().equals("Port")) {
        if (!island.getType().equals("SeaTile")) {
            boolean trouve = false;
    
            for (Direction dir : Direction.values()) {
                int newX = x + dir.getDirX();
                int newY = y + dir.getDirY();
    
                
                if (newX >= 0 && newX < this.Board.getRows() && newY >= 0 && newY < this.Board.getColumns()) {
                    Island adjacentIsland = this.Board.getIslandAtPostion(newX, newY);
    
                    if (adjacentIsland != null && adjacentIsland.getType().equals("SeaTile")) {
                        this.Board.setBuildingAtPosition(building, x, y);
                        System.out.println(building.getType() + " has been set " + island.getType().charAt(0) + " (" + x + "," + y + ")");
                        trouve = true;
                        building.setPosition(new Position(x, y));
                        break; 
                    }
                }
            }

      

            if(!trouve){
                throw new CantMakeThisActionException("Le port doit être adjacent à une tuile mer !");
            }

        }
        else{
            throw new CantMakeThisActionException("Le port ne peut pas être placé directement sur la mer !");
        }

       }else {
        
        if(!island.getType().equals("SeaTile")){
            this.Board.setBuildingAtPosition(building, x, y);
            System.out.println(building.getType() + " has been set on " + island.getType().charAt(0) + " (" + x + "," + y + ")");
            this.getCurrentPlayer().addBuilding(building);
            building.setPosition(new Position(x, y));
        }
        else {
            throw new CantMakeThisActionException("Impossible de placer un bâtiment terrestre sur la mer !");
        }
        }
       
    }

    /*
     * Method to add a robber to a player
     * @throws CantMakeThisActionException if there are no more robber available
     */
    public void addRobberTo() throws CantMakeThisActionException{
        if (this.Robber > 0){
            this.Robber = this.Robber - 1;
            ((PlayerDemeter) this.getCurrentPlayer()).addRobber();
        }
        else {
            throw new CantMakeThisActionException("Il n'y a plus de voleur disponible");
        }
    
    }

    //Pour les tests
    /**return true if at this position you can place a Port
     * @param x the coordinate x
     * @param y the coordinate y
     * @param board the board
     * @return true if at this position we can place a Port
     */
    public boolean isValidPortPosition(int x, int y, Board board) {
        
        Island island = board.getIslandAtPostion(x, y);
    
        
        if (island.getType().equals("SeaTile")) {
            return false;
        }
    
        
        if (island.getBuilding() != null) {
            return false;  
        }
    
       
        for (Direction dir : Direction.values()) {
            int newX = x + dir.getDirX();
            int newY = y + dir.getDirY();
    
           
            if (newX >= 0 && newX < board.getRows() && newY >= 0 && newY < board.getColumns()) {
                Island adjacentIsland = board.getIslandAtPostion(newX, newY);
    
               
                if (adjacentIsland != null && adjacentIsland.getType().equals("SeaTile")) {
                    return true;
                }
            }
        }
       
    
        return false;
    }


    /**
     * intialize the game with the two buildings for the players
     */
    public void Initializes(){
        //premier tour 

        for(int i=0; i < this.players.size(); i++){
            this.currPlayer = this.players.get(i);
            System.out.println(this.currPlayer.getName()+ " OU VOULEZ VOUS PLACER VOTRE PREMIERE"+
            (this.currPlayer instanceof PlayerDemeter ? "FERME" : "ARMY") + " ?");
            try{
                this.AskForFreeBuilding(console);
            }
            catch(WarriorMinimumException e){
                e.printStackTrace();
            } 
            

        }

        for (int i = 0; i < players.size(); i++) {
            this.currPlayer = players.get(i);
            System.out.println(this.currPlayer.getName() + 
                " OU VOULEZ VOUS PLACER VOTRE DEUXIEME " + 
                (this.currPlayer instanceof PlayerDemeter ? "FERME" : "ARMY") + " ?");
            try{ 
                this.AskForFreeBuilding(this.console);
            }
            catch(WarriorMinimumException e){
                e.printStackTrace();
            } 
        }
    
        
        this.currPlayer = players.get(0);  
        this.currentPlayerindex = 0;


    }







    /**ask to the players where they want to place their free army
     * @param list listchooser
     * @throws WarriorMinimumException if there is not the required number of warriors
     */
    public void AskForFreeBuilding(ListChooser list) throws WarriorMinimumException{
        System.out.println("Ou voulez vous placer votre batiment gratuit ?\n");
        System.out.println("Voici les positions possibles : ");
        List<Position> positions = this.Board.getPositions();
        for (int i = 0; i < positions.size(); i++) {
            Island test = this.Board.getIsland(positions.get(i));
            System.out.println("[" + (i+1) + "] - (" + positions.get(i).getX() + "," + positions.get(i).getY() + ") de type : "+ test.getType() );
        }
        Position res = list.choose("", positions);
        switch(this.gameType){
            case ARES:
                Army army = new Army(1);
                army.setPosition(res);
                army.setOwner(this.getCurrentPlayer());
                this.Board.setBuildingAtPosition(army, res.getX(), res.getY());
                this.getCurrentPlayer().addBuilding(army);
                System.out.println("L'armée a été placée à la position " + res.getX() + "," + res.getY() + " for " +this.getCurrentPlayer().getName()+"\n");
                
                break;
            case DEMETER:
                Farm farm = new Farm(1);
                farm.setPosition(res);
                farm.setOwner(this.getCurrentPlayer());
                this.Board.setBuildingAtPosition(farm, res.getX(), res.getY());
                this.getCurrentPlayer().addBuilding(farm);
                System.out.println("La  ferme   a été placée à la position " + res.getX() + "," + res.getY() + " for " +this.getCurrentPlayer().getName()+"\n");
              
                break;
        }
       
    }



    /**Give randomly an objectif to the both players
     * Give randomly an ojectifs to the players
     * they're not the same objectifs necessarily
     */
    public void giveObjectiveToPlayers(){
        Random alea = new Random();
        
        for(Player p : this.players){
            if(p instanceof PlayerAres){
                int index = alea.nextInt(this.allObjectives.size());
                Objective obj = this.allObjectives.get(index);
                ((PlayerAres)p).setObjective(obj);
            }
        }
    }


    /**Display the objectives for the player
     * 
     */
    public void displayObjectives(){

        for(Player p : this.players){
            System.out.println("L'objectif du joueur "+ p.getName()+ " est : "+ ((PlayerAres) p).getObjective().getDescription());
        }
      
    }

    /**Display the information about who won
     * 
     */
    public void displayWinner(){
        List<Player> winners = new ArrayList<>();

        for(Player p : this.players){
            if(p instanceof PlayerAres){
                if(((PlayerAres)p).isObjectiveAccomplished(this)){
                    winners.add(p);
                
                }
            }
        }

        if(winners.isEmpty()){
            System.out.println("Aucun joueur n'a encore atteint son objectif");
        }
        else{
            for(Player p: winners){
                System.out.println("Le joueur "+ p.getName()+ " a accompli son objectif en premier");
                System.out.println("Le joueur "+p.getName()+" a gagné !!");
            }
        }

        for(Player p : this.players){
            if(!winners.contains(p)){
                System.out.println("Le joueur "+ p.getName()+ " a perdu !!!");
            }

        }



    }



    /**principale method to play Ares game
     * @param rows the number of rows
     * @param columns the number of columns
     * @throws WarriorMinimumException if there is not the required number of warriors
     * @throws CantMakeThisActionException if the action cannot be done
     * do a game with the two players
     */
    public void PlayAresGame(int rows, int columns) throws WarriorMinimumException, CantMakeThisActionException{
        if(rows < 10 || columns < 10 || rows > 20 || columns > 20){
            throw new CantMakeThisActionException("la taille du plateau n'est pas valide");
        }

        this.buildBoard(rows, columns);
        this.Board.trucBoard();
        this.DetectAllIslands();
        System.out.println(this.getDetectedIslands().size() + " îles détectées sur le plateau.");
        //Donne les objectifs aux joueurs
        this.giveObjectiveToPlayers();
        System.out.println("\n");


        System.out.println("=== OBJECTIF DES JOUEURS ===");
       
        for(Player p : this.players){
            if(p instanceof PlayerAres){
                System.out.println(p.getName()+ " : "+ ((PlayerAres) p).getObjective().getDescription());
            }
        }
        System.out.println("\n");
        this.Board.display(false,this.players);
        System.out.println("\n");


        

            this.Initializes();
           for(Player p : this.players){
            System.out.println("Les batiments de "+ p.getName()+" sont :");
            p.displayBuildings();
            System.out.println("\n");
           }
        


        System.out.println("\n=== LISTE DES PRIX DES BÂTIMENTS ===");
        this.printAllPricesBuilds();
        System.out.println("\n");

        int n=1;
        boolean partieEnd = false;

        while(!partieEnd){

            System.out.println("#######TOUR "+n+"#######");

            System.out.println("\n");
            System.out.println("####### Recolte #######");
            System.out.println("\n");

            for(Player p : this.players){
                System.out.println("=====Ressources du joueur "+p.getName()+ "=====");
                p.displayBuildings();
                this.Board.displayYield(p);
                p.displayResources();
                System.out.println("\n");
            }


            for(int i=0;i<this.players.size();i++){
                PlayerAres p = (PlayerAres) this.getCurrentPlayer();

                System.out.println("###### "+ p.getName()+" J O U E######");
                System.out.println("\n");
                this.Board.display(false, this.players);
                System.out.println("\n");

                try {
                    this.AskActionAres(console);
                } catch (Exception e) {
                    System.out.println("Erreur lors de l'exécution de l'action : " + e.getMessage());
                }

                if(p instanceof PlayerAres && p.isObjectiveAccomplished(this)){
                    partieEnd =true;
                    break;
                }
                this.swapPlayer();
            }
      

        n++;
        

         
        }
        System.out.println("\n");



        
        System.out.println("=== FIN DE LA PARTIE ===");
        System.out.println("\n");
       this.Board.display(false,this.players);
        System.out.println("\n");
        System.out.println("=== OBJECTIFS DES JOUEURS ===");

        this.displayObjectives();
        System.out.println("\n");
       this.displayWinner();


    }







    /**
     * deletes the building at wanted position on the board and to the player
     * @param x the absiss
     * @param y the ordone
     * @param player the players thats get his building removed
     */
    public void deleteBuildingAtPosition(int x,int y,Player player) {
        player.removeBuilding(this.Board.getBuildingAtPosition(new Position(x, y)));
        this.Board.getIsland(new Position(x, y)).setBuilding(null);
        
    }


    //Pour les tests
    /**return true if at this position we can place a building
     * @param x the coordinate x
     * @param y the coordinate y
     * @param board the reference to the board
     * @return true if at this position we can place a building
     */
    public boolean isValidBuildingPosition(int x, int y, Board board){

        Island island = board.getIslandAtPostion(x,y);

        if(island.getType().equals("SeaTile") || island.getBuilding() == null){
            return false;
        }

        for(Direction dir : Direction.values()){
            int newX = x + dir.getDirX();
            int newY = y + dir.getDirY();

            if (newX >= 0 && newX < board.getRows() && newY >= 0 && newY < board.getColumns()) {
                Island adjacentIsland = board.getIslandAtPostion(newX, newY);

             if(!adjacentIsland.getType().equals("SeaTile")){
                    return true;
                }

            }

        }
                return false;


    }



    /**return the list of building with the same type of the parameter
     * @param buildingType a building 
     * @return a list of the building who have the same type that parameter
     */
    public List<Position> getPositionByType (Class<?> buildingType){
        int rows = this.Board.getRows();
        int col = this.Board.getColumns();
        List<Position> poses = new ArrayList<>();

        for(int x=0;x<rows;x++){
            for(int y=0;y<col;y++){
                Island ile = this.Board.getIslandAtPostion(x, y);
                if(ile.getBuilding() != null && buildingType.isInstance(ile.getBuilding())){
                    poses.add(new Position(x, y));

                }
            }
        }
        return poses;
    }


    /**return a list of Position where a port can be build
     * @return a list of Position where a port can be build
     */
    public List<Position> gePositionsForPort(){

        int rows = this.Board.getRows();
        int col = this.Board.getColumns();
        List<Position> poses = new ArrayList<>();

        for(int x=0;x<rows;x++){
            for(int y=0;y<col;y++){
                if(this.isValidPortPosition(x, y, this.Board)){
                    poses.add(new Position(x, y));
                }
            }
        }
        return poses;

    }


    /**return the list of adjacents position
     * @param pos the position where we want to find his adjacents position
     * @return the list of adjacents position
     */
    public List<Position> getAdjacentPositions(Position pos){
        int rows = this.Board.getRows();
        int col = this.Board.getColumns();
        List<Position> poses = new ArrayList<>();

       for(Direction dir : Direction.values()){
        int newX = pos.getX() + dir.getDirX();
        int newY = pos.getY() + dir.getDirY();

        if (newX >= 0 && newX < rows && newY >= 0 && newY <col) {

            Position test = new Position(newX, newY);
            Island ile = this.Board.getIsland(pos);

            if(! ile.getType().equals("Seatile")){
                poses.add(test);
            }
          
       }

    }
    return poses;
    
    }


    
    /**
     * provide the detected island attribute value
     * @return  the hashMap of detected island in the current game
     */
    public HashMap<Integer,ArrayList<Island>> getDetectedIslands(){
        return this.detectedIsland;
    }




    /**
     * function that set into detectedIsland attribute all the big islands of the map of Board attribute
     */
    public void DetectAllIslands(){
        
        for (int i = 0;i<this.Board.getRows();i++){
            for(int j = 0;j<this.Board.getColumns();j++){
                Island ile = this.Board.getIslandAtPostion(i, j);
                boolean isAlreadyDetectedIsland = false;
                if(!ile.getType().equals("SeaTile")){
                    for(ArrayList<Island> visitedIsland : this.detectedIsland.values()){
                        if (visitedIsland.contains(ile)){
                            isAlreadyDetectedIsland = true;
                            break;
                        }
                    }

                    if(!isAlreadyDetectedIsland){
                        ArrayList<Island> newIslandDetected = new ArrayList<>();
                        this.getallRecursiveAdjacentIslands(i, j, newIslandDetected);
                        this.detectedIsland.put(this.detectedIsland.isEmpty() ? 1 : Collections.max(this.detectedIsland.keySet()) + 1, newIslandDetected);
                    }
                }
            }
        }
    }


    /**
     * recursive funtion that sets into the visitedIsland parameter the adjacents cells
     * @param x abciss
     * @param y ordone
     * @param visitedIslands the liste that will be modified to put in all adjacent cell
     */
    private void getallRecursiveAdjacentIslands(int x,int y,ArrayList<Island> visitedIslands){
        if(x<0 || x >= this.Board.getRows() || y <0 || y >= this.Board.getColumns()){
            return ;
        }
        Island island = this.Board.getIslandAtPostion(x, y);
        
        if(visitedIslands.contains(island) || island.getType().equals("SeaTile")) return ;

        List<Position> adjacent = this.getAdjacentPositions(new Position(x, y));

        visitedIslands.add(island);

        for (Position adjaPosition : adjacent){
            this.getallRecursiveAdjacentIslands(adjaPosition.getX(), adjaPosition.getY(), visitedIslands);
        }


    }
    

    

    /**
     * fills the given hashMap with demeter actions
     * @param actionHashMap the HashMap with demeter actions
     */
    private  void initializeDemeterActionsHasMap(HashMap<Integer,Action> actionHashMap){
        BuildFarm buildFarm = new BuildFarm(this);
        BuildPortDemeter BuildPort = new BuildPortDemeter(this);
        UpgrateFarmInExploitation upgradeFarm = new UpgrateFarmInExploitation(this);
        ExchangeRessourcesViaPort exchangeViaPort = new ExchangeRessourcesViaPort(this);
        Exchange3Ressources exchange3Ressources = new Exchange3Ressources(this);
        BuyRobber buyRobber = new BuyRobber(this);
        PlayRobber playRobber = new PlayRobber(this);
        actionHashMap.put(1, buildFarm);
        actionHashMap.put(2, BuildPort);
        actionHashMap.put(3, upgradeFarm);
        actionHashMap.put(4, exchangeViaPort);
        actionHashMap.put(5, exchange3Ressources);
        actionHashMap.put(6, buyRobber);
        actionHashMap.put(7,  playRobber);

    }



  

    /**
     * the demeter game 
     * @param row the row of the board
     * @param collumns the collumns of the board  
     * @throws CantMakeThisActionException if the action cannot be done
     */
    public void playDemeterGame(int row,int collumns) throws CantMakeThisActionException{

        if(row < 10 || collumns < 10 || row > 20 || collumns > 20){
            throw new CantMakeThisActionException("la taille du plateau n'est pas valide");
        }

        this.buildBoard(row, collumns);
        this.Board.trucBoard();
        this.Board.display(true, this.players);

        this.DetectAllIslands();

        int cpt = 1;
        for(ArrayList<Island> islands : this.detectedIsland.values()){
            System.out.print("Positions des tiles de l'ile numero "+ cpt+ " : ");
            for(Island ile : islands){
                System.out.print("("+ile.getPosition().getX()+ ","+ile.getPosition().getY()+") ");
            }
            cpt++;
            System.out.println("\n");
        }

        try {
            this.Initializes();
        } catch (Exception e) {
            // TODO: handle exception
           System.out.println( e.getMessage());
        }
       

        int cptTours =1;
        boolean partieEnd = false;
        PlayerDemeter winner = null;

        while (!partieEnd) {
            System.out.println("\n\n");
    
            System.out.println("########################## TOUR " + cptTours + " ###########################");
            System.out.println("\n------------- DEBUT DU TOUR " + cptTours + "  -------------\n");
    
            // Phase de recolte pour tous les joueurs au début du tour
            for (Player p : this.players) {
                System.out.println("######## Ressources pour " + p.getName() + " ########");
                p.displayBuildings();
                this.Board.displayYield(p);
                p.displayResources();
                System.out.println();
            }
    
            // Chaque joueur effectue son action
            for (int i = 0; i < this.players.size(); i++) {
                Player currentPlayerForAction = this.getCurrentPlayer();
                System.out.println("C'EST AU TOUR DE " + currentPlayerForAction.getName() + " DE JOUER\n");
                this.Board.display(false, this.players); 
    
                try {
                    this.AskActionDemeter(console);
                } catch (Exception e) {
                    System.out.println("VOTRE ACTION N'A PAS FONCTIONNÉ CAR : " + e.getMessage());
                }
    
                if (currentPlayerForAction instanceof PlayerDemeter ) {
                    PlayerDemeter pd = (PlayerDemeter) currentPlayerForAction;
                    int point = pd.getNumberofFarmsAndExploitations() + this.getPointsForFarmAndExploitationOnDifferent(pd);
                    System.out.println(pd.getName() + " POSSEDE " + point + " POINTS");
    
                    if (point >= 12) {
                        partieEnd = true;
                        winner = pd;
                        break; 
                    }
                }
                System.out.println("\n");
    
                this.swapPlayer();
            }
    
            
            if (partieEnd) {
                break;
            }
    
            cptTours++;
    
            System.out.println("\n");
            this.printAllPricesBuilds();
            System.out.println("\n");
        }
    
        System.out.println("=== FIN DE LA PARTIE ===\n");
    
        for (Player p : this.players) {
            if (p instanceof PlayerDemeter ) {
                PlayerDemeter pd = (PlayerDemeter) p;
                int pts = pd.getNumberofFarmsAndExploitations()
                        + this.getPointsForFarmAndExploitationOnDifferent(pd);
                System.out.println(p.getName() + " POSSEDE " + pts + " POINTS");
            }
        }
    
        System.out.println("\n");
        if (winner != null) {
            System.out.println(winner.getName() + " a gagné cette partie !");
            for (Player p : this.players) {
                if (!p.equals(winner)) {
                    System.out.println(p.getName() + " a perdu !!!");
                }
            }
            

    }
}

            
    
        
       

    


    /**Ask to the player wich action he wants to do
     * @param list the listChooser
     * @throws CantMakeThisActionException if the action cannot be done
     */
    public void AskActionAres(ListChooser list) throws CantMakeThisActionException{

        Map<String, String> actions = new LinkedHashMap<>();
        actions.put("none", "ne fait rien");
        actions.put("exchange", "échange des ressources (Gratuit)");
        actions.put("army", "déploie une armée (1 Wood, 1 Wheat et 1 Sheep)");
        actions.put("camp", "upgrade vers un camp (2 Wood, 3 Ore) ");
        actions.put("port", "construit un port (1 Wood, 2 Sheep)");
        actions.put("base", "déployer des guerriers (Gratuit)");
        actions.put("warrior", "achète 5 guerriers (2 Wheat, 2 Sheep, 1 Ore)");
        actions.put("buysecret","acheter une arme secrète (1 Ore, 1 Wood)");
        actions.put("attack", "attaque (Gratuit)");

    List<String> codes = new ArrayList<>(actions.keySet());

    
    System.out.println("Choisissez une action");
    for (int i = 0; i < codes.size(); i++) {
        System.out.println("[" + (i+1) + " - " + actions.get(codes.get(i)) + "]");
    }

    String choix = list.choose("action choisie : ", codes);

    switch (choix) {
        case "none":
            System.out.println("Vous ne faites rien ce tour.\n");
            System.out.println("\n");
            break;
        case "exchange":
            System.out.println("Vous échangez des ressources.\n");
            Exchange3Ressources e3r = new Exchange3Ressources(this);
            this.currPlayer.act(e3r);
            System.out.println("\n");
            break;
        case "buysecret":
            System.out.println("Vous achetez une arme secrète.\n");
            BuySecretWeapon bsw = new BuySecretWeapon(this);
            this.currPlayer.act(bsw);
            System.out.println("\n");
            break;
        case "army":
            System.out.println("Vous déployez une armée.\n");
            BuildArmy b = new BuildArmy(this);
            this.currPlayer.act(b);
            System.out.println("\n");
            break;
        case "camp":
            System.out.println("Vous faites evoluez en camp.\n");
            UpgradeArmyInCamp uac = new UpgradeArmyInCamp(this);
            this.currPlayer.act(uac);
            System.out.println("\n");
            break;
        case "port":
            System.out.println("Vous construisez un port.\n");
            BuildPortAres bpa = new BuildPortAres(this);
            this.currPlayer.act(bpa);
            System.out.println("\n");
            break;
        case "base":
            System.out.println("Vous déployez des guerriers.\n");
            PutWarriorInArmyInCamp pwa = new PutWarriorInArmyInCamp(this);
            this.currPlayer.act(pwa);
            System.out.println("\n");
            break;
        case "warrior":
            System.out.println("Vous achetez 5 guerriers.\n");
            Add5WarriorInStock add5 = new Add5WarriorInStock(this);
            this.currPlayer.act(add5);
            System.out.println("\n");
            break;
        case "attack":
            System.out.println("Vous attaquez un voisin.\n");
            AttackNeighbor an = new AttackNeighbor(this);
            this.currPlayer.act(an);
            System.out.println("\n");
            break;
        default:
            System.out.println("Action inconnue.\n");
            break;
    }

    }


    


    /**Ask to the player wich action he wants to do
     * @param list the listChooser
     * @throws CantMakeThisActionException if the action cannot be done
     */
    public void AskActionDemeter(ListChooser list) throws CantMakeThisActionException{

        Map<String, String> actions = new LinkedHashMap<>();
        actions.put("none", "ne fait rien");
        actions.put("exchangePort", "échange des ressources via un port (FREE (vous  devez  posséder  un  port ))");
        actions.put("farm", "construire une ferme  (1  WOOD  ,1  ORE)");
        actions.put("upgrade", "upgrade une ferme en exploitation  (2  WOOD ,1  WHEAT ,1SHEEP)");
        actions.put("port", "construire un port  (1  WOOD,2  SHEEP)");
        actions.put("buyrobber", "acheter un voleur  (1  ORE,1  WOOD,1  WHEAT)");
        actions.put("exchange3", "échange 3 ressources sans port  (FREE)");
        actions.put("robber", "jouer le voleur  (FREE  (vous  devez  posseder  un  voleur))");

        
    
        List<String> codes = new ArrayList<>(actions.keySet());
    
        System.out.println("Voici les actions disponibles :");
        for (int i = 0; i < codes.size(); i++) {
            System.out.println("[" + (i+1) + " - " + actions.get(codes.get(i)) + "]");
        }
    
        String choix = list.choose("Quelle action voulez-vous faire ?", codes);
    
        switch (choix) {
            case "none":
                System.out.println("Vous ne faites rien ce tour.");
                System.out.println("\n");
                break;
            case "buyrobber":
                System.out.println("Vous achetez un voleur.");               
                this.currPlayer.act(new BuyRobber(this));
                System.out.println("\n");
                break;
            case "farm":
                System.out.println("Vous construisez une ferme.");
                this.currPlayer.act(new BuildFarm(this));
                System.out.println("\n");
                break;
            case "upgrade":
                System.out.println("Vous faites évoluer une ferme en exploitation.");
                this.currPlayer.act(new UpgrateFarmInExploitation(this));
                System.out.println("\n");
                break;
            case "exchange3":
                System.out.println("Vous échangez 3 ressources sans port.");
                this.currPlayer.act(new Exchange3Ressources(this));
                System.out.println("\n");
                break;
            case "port":
                System.out.println("Vous construisez un port.");
                this.currPlayer.act(new BuildPortDemeter(this));
                System.out.println("\n");
                break;
            case "exchangePort":
                System.out.println("Vous échangez des ressources via un port.");
                this.currPlayer.act(new ExchangeRessourcesViaPort(this));
                System.out.println("\n");
                break;
            case "robber":
                System.out.println("Vous jouez le voleur.");
                this.currPlayer.act(new PlayRobber(this));
                System.out.println("\n");
                break;
            default:
                System.out.println("Action non reconnue.");
                System.out.println("\n");
                break;
        }

        
    }


    /*
     * methood to get the points of a farm and exploitation on different
     * @param player a player demeter
     * @return int the points    
     */
    private  int  getPointsForFarmAndExploitationOnDifferent(PlayerDemeter  player){

        Set<Integer>  islandsIds  =  new  HashSet<>();
        for(Building  b  :  player.getBuildings()){
            if  (b  instanceof  Farm  ||  b  instanceof  Exploitation)
                islandsIds.add(this.getIslandIdFromTile(this.Board.getIsland(b.getPosition())));
        }

        if(islandsIds.size()  <=  1){
            return  0;
        }
        else  if  (islandsIds.size()  ==  2){
            return  1;
        }
        else{
            return  2;
        }
        
    }






    /**
     * check if the player owns at least one building on the given island
     * @param p the player
     * @param islandId the id of the island in detectedIsland
     * @return true if the player owns at least one building on the island
     * 
     */
    public boolean doesPlayerOwnIsland(PlayerAres p,int islandId){
        ArrayList<Island> islandTiles = this.detectedIsland.get(islandId);

        if(islandTiles == null){
            return false;
        }

        for(Island tile : islandTiles){
            Building b = tile.getBuilding();
            if(b != null && b.getOwner().equals(p)){
                return true;
            }
           
        }
        return false;
    }


    /**return the id for the island thanks to the tuile
     * @param targetTile the tile we want to find the id
     * @return the id of the island where the tile is
     */
    public int getIslandIdFromTile(Island targetTile) {
        for (Map.Entry<Integer, ArrayList<Island>> entry : this.detectedIsland.entrySet()) {
            if (entry.getValue().contains(targetTile)) {
                return entry.getKey();
            }
        }
        return -1; 
    }


    /**return true if the player has at least two buildings
     * @param p the player
     * @return true if the player has at least two buildings
     */
    public boolean hastwoBuildings(PlayerAres p){

        for (Map.Entry<Integer, ArrayList<Island>> entry : this.detectedIsland.entrySet()) {
            int count = 0;
            for (Island tile : entry.getValue()) {
                Building b = tile.getBuilding();
                if (b != null && b.getOwner() == p) {
                    count++;
                }
            }
            if (count > 0 && count < 2) {
                return false;
            }
        }
        return true;

    }

    



}