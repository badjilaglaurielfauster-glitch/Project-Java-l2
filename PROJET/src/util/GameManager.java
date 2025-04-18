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
    protected Player player1;
    protected Player player2;
    protected Player currentPlayer;
    protected Board Board;
    protected int Robber; 
    protected ListChooser console;
    protected ListChooser random;
    protected HashMap<Integer,ArrayList<Island>> detectedIsland;
    protected ArrayList<Objective> allObjectives;
    protected TypeGame gameType;


    public GameManager(Player player1,Player player2, TypeGame gameType){
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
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
            this.player1 = player1;
            this.player2 = player2;
            this.currentPlayer = player1;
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

    

    /***
     * provide the player number 1
     * @return the player 1
     */
    public Player getPlayer1(){
        return this.player1;
    }

    /***
     * provide the player number 2
     * @return the player 2
     */
    public Player getPlayer2(){
        return this.player2;
    }



    
    /*
     * Give the current player
     * @return the current player
     */
    public Player getCurrentPlayer () {

        return this.currentPlayer;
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

    /*
     * Give not the current player, the other player
     * @return the other player
     */
    public Player getOtherPlayer(){
        if (this.currentPlayer.equals(this.player1)){
            return this.player2;
        }
        else {
            return this.player1;
        }
    }

    /*
     * swaps the current player
     */
    public void swapPlayer(){
        if (this.currentPlayer.equals(this.player1)){
            this.currentPlayer = this.player2;
        }
        else {
            this.currentPlayer = this.player1;
        }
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
            this.currentPlayer.addBuilding(building);
            building.setPosition(new Position(x, y));
        }
        else {
            throw new CantMakeThisActionException("Impossible de placer un bâtiment terrestre sur la mer !");
        }
        }
       
    }

    public void addRobberTo() throws CantMakeThisActionException{
        if (this.Robber > 0){
            this.Robber = this.Robber - 1;
            ((PlayerDemeter) this.currentPlayer).addRobber();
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


    /**intialize the game with the two buildings for the players
     * @throws WarriorMinimumException 
     * 
     */
    public void Initializes() throws WarriorMinimumException{
        //premier tour joueur

        System.out.println(this.player1.getName() + " OU VOULEZ VOUS PLACER VOTRE PREMIERE  "  +  (player1  instanceof  PlayerDemeter  ?  "FERME":"ARMY")  +  "?");
        this.AskForFreeBuilding(this.console);
        //Change passe au joueur 2
        this.swapPlayer();
        System.out.println(this.player2.getName() + " OU VOULEZ VOUS PLACER VOTRE PREMIERE "  +  (player2  instanceof  PlayerDemeter  ?  "FERME":"ARMY")+  "?");
        this.AskForFreeBuilding(this.console);
        //joueur 2 place son deuxieme batiment
        System.out.println(this.player2.getName() + " OU VOULEZ VOUS PLACER VOTRE DEUXIEME "+  (player1  instanceof  PlayerDemeter  ?  "FERME":"ARMY")+  "?");
        this.AskForFreeBuilding(this.console);
        this.swapPlayer();
        //joueur 1 place son deuxieme batiment
        System.out.println(this.player1.getName() + " OU VOULEZ VOUS PLACER VOTRE DEUXIEME "+  (player2  instanceof  PlayerDemeter  ?  "FERME":"ARMY")+  "?");
        this.AskForFreeBuilding(this.console);

    }







    /**ask to the players where they want to place their free army
     * @param list listchooser
     * @throws WarriorMinimumException 
     */
    public void AskForFreeBuilding(ListChooser list) throws WarriorMinimumException{
        System.out.println("Ou voulez vous placer votre batiment gratuit ?\n");
        System.out.println("Voici les positions possibles : ");
        List<Position> positions = this.Board.getPositions();
        for (int i = 0; i < positions.size(); i++) {
            System.out.println("[" + (i+1) + " - " + positions.get(i).getX() + "," + positions.get(i).getY() + "]");
        }
        Position res = list.choose("", positions);
        switch(this.gameType){
            case ARES:
                Army army = new Army(1);
                army.setPosition(res);
                army.setOwner(this.currentPlayer);
                this.Board.setBuildingAtPosition(army, res.getX(), res.getY());
                this.currentPlayer.addBuilding(army);
                System.out.println("L'armée a été placée à la position " + res.getX() + "," + res.getY() + " for " +this.currentPlayer.getName()+"\n");
                
                break;
            case DEMETER:
                Farm farm = new Farm(1);
                farm.setPosition(res);
                farm.setOwner(this.currentPlayer);
                this.Board.setBuildingAtPosition(farm, res.getX(), res.getY());
                this.currentPlayer.addBuilding(farm);
                System.out.println("La  ferme   a été placée à la position " + res.getX() + "," + res.getY() + " for " +this.currentPlayer.getName()+"\n");
              
                break;
        }
       
    }



    /**Give randomly an objectif to the both players
     * Give randomly an ojectifs to the players
     * they're not the same objectifs necessarily
     */
    public void giveObjectiveToPlayers(){
        Random rand = new Random();
        int randomIndex = rand.nextInt(this.allObjectives.size());
        Objective objective = this.allObjectives.get(randomIndex);
        ((PlayerAres)this.player1).setObjective(objective);
        int randomIndex2 = rand.nextInt(this.allObjectives.size());
        ((PlayerAres)this.player2).setObjective(this.allObjectives.get(randomIndex2));       
    }


    /**Display the objectives for the player
     * 
     */
    public void displayObjectives(){
        System.out.println("L'objectif du joueur " + this.player1.getName() + " est : " + ((PlayerAres)this.player1).getObjective().getDescription());
        System.out.println("L'objectif du joueur " + this.player2.getName() + " est : " + ((PlayerAres)this.player2).getObjective().getDescription());
    }

    /**Display the information about who won
     * 
     */
    public void displayWinner(){
        if(((PlayerAres)this.player1).isObjectiveAccomplished(this)){
            System.out.println("Le joueur " + this.player1.getName() + " a accompli son objectif !");
            System.out.println("Le joueur " + this.player1.getName() + " a gagné !");
            System.out.println("le joueur " + this.player2.getName() + " a perdu !");
        }
        else if(((PlayerAres)this.player2).isObjectiveAccomplished(this)){
            System.out.println("Le joueur " + this.player2.getName() + " a gagné !");
            System.out.println("Le joueur " + this.player2.getName() + " a accompli son objectif !");
            System.out.println("le joueur " + this.player1.getName() + " a perdu !");
        }
    }



    /**principale method to play Ares game
     * @param rows the number of rows
     * @param columns the number of columns
     * @throws WarriorMinimumException
     * @throws CantMakeThisActionException
     * do a game with the two players
     */
    public void PlayAresGame(int rows, int columns) throws WarriorMinimumException, CantMakeThisActionException{
        if(rows < 10 || columns < 10 || rows > 20 || columns > 20){
            throw new CantMakeThisActionException("le plateau n'est pas valide");
        }

        this.buildBoard(rows, columns);
        this.Board.trucBoard();
        this.DetectAllIslands();
        System.out.println(this.getDetectedIslands().size() + " îles détectées sur le plateau.");
        PlayerAres player1 = (PlayerAres) this.getCurrentPlayer();
        PlayerAres player2 = (PlayerAres) this.getOtherPlayer();
        this.giveObjectiveToPlayers();
        System.out.println("\n");


        System.out.println("=== OBJECTIF DES JOUEURS ===");
        System.out.println(player1.getName() + " : " + player1.getObjective().getDescription());
        System.out.println(player2.getName() + " : " + player2.getObjective().getDescription());
        System.out.println("\n");
        this.Board.display(false,this);
        System.out.println("\n");


        try {

            this.Initializes();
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
        this.printAllPricesBuilds();
        System.out.println("\n");

        int n=1;

        while(!player1.isObjectiveAccomplished(this) && !(player2.isObjectiveAccomplished(this))){

            System.out.println("### TOUR "+n+" ###");

            System.out.println("\n");
            System.out.println("####### Recolte #######");
            System.out.println("\n");

            System.out.println("=== Ressources du joueur " + player1.getName() + " ===");
            this.Board.displayYield(player1); 
            player1.displayResources();
            System.out.println("\n");

            System.out.println("=== Ressources du joueur " + player2.getName() + " ===");
            this.Board.displayYield(player2);
            player2.displayResources();
            System.out.println("\n");

            System.out.println("### " + this.getCurrentPlayer().getName().toUpperCase() + " J O U E ###");
            System.out.println("\n");

            this.Board.display(false, this);
            System.out.println("\n");

        
        try {
            this.AskActionAres(this.getConsoleChoose());
        } catch (Exception e) {
            System.out.println("Erreur lors de l'exécution de l'action : " + e.getMessage());
        }

        

        n++;
        this.swapPlayer();

         
        }
        System.out.println("\n");



        
        System.out.println("=== FIN DE LA PARTIE ===");
        System.out.println("\n");
       this.Board.display(false,this);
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
     * @param buildingType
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



  

    public void playDemeterGame(int row,int collumns){
        
        this.buildBoard(row,collumns);
        this.Board.trucBoard();
        this.Board.display(true, this);
        int cpt = 1;
        int cptTours = 1;

        int  player1Points  =  ((PlayerDemeter)this.player1).getNumberofFarmsAndExploitations()  +  this.getPointsForFarmAndExploitationOnDifferent((PlayerDemeter)this.player1);
        int  player2Points  =  ((PlayerDemeter)this.player2).getNumberofFarmsAndExploitations()  +  this.getPointsForFarmAndExploitationOnDifferent((PlayerDemeter)this.player2);



        HashMap<Integer,Action> actionHashMap = new HashMap<>();

        this.initializeDemeterActionsHasMap(actionHashMap);

        this.DetectAllIslands();


        try{
            this.Initializes();
        }
        catch(WarriorMinimumException  e){

        }
        
        

        for (ArrayList<Island> islands : this.detectedIsland.values()){
            System.out.print("positions des tiles de l'ile numero " + cpt + " :   " );
            for (Island i : islands){
                System.out.print("("+ i.getPosition().getX() + "," + i.getPosition().getY() + ")   " );
            }
            cpt ++; 
            System.out.println("\n");
            System.out.println("\n");
        }

        while(!(player1Points>= 12) && !(  player2Points  >= 12)){
            
            System.out.println("\n\n");
            if  (cptTours>1)  System.out.println("##########################CHANGEMENT DE TOUR###########################");
            System.out.println("\n\n");
            
            System.out.println("\n\n");
            System.out.println("------------- TOUR " + cptTours + "------------");
            this.Board.display(false, this);
            System.out.println("C'EST AU TOUR DE  " + this.currentPlayer.getName() + "  DE JOUER ");

            

            System.out.println("\n");

            this.currentPlayer.displayBuildings();


            this.Board.displayYield(currentPlayer);

            System.out.println("\n");
            this.player1.displayResources();

            System.out.println("\n");
            this.player2.displayResources();


            
            
            boolean HasFinishedTurn = false;

            while(!HasFinishedTurn){
                try{
                    this.AskActionDemeter(this.getConsoleChoose());



                    HasFinishedTurn = true;

                }
                catch(CantMakeThisActionException e){
                    System.out.println("VOTRE  ACTION  N'A  PAS  FONCTIONNé  CAR  :  "  +  e.getMessage());
                    System.out.println("\n");
                    System.out.println("VEUILLEZ  EFFECTUER  UNE  ACTION  VALIDE");
                }
            }


            

            if(this.currentPlayer  ==  player1){
                player1Points  =  ((PlayerDemeter)this.player1).getNumberofFarmsAndExploitations()  +  this.getPointsForFarmAndExploitationOnDifferent((PlayerDemeter)this.player1);
                System.out.print(player1.getName()  +  "  POSSEDE  "  +  player1Points  +  "POINTS  " );
            }else{
                
                player2Points  =  ((PlayerDemeter)this.player2).getNumberofFarmsAndExploitations()  +  this.getPointsForFarmAndExploitationOnDifferent((PlayerDemeter)this.player2);
                System.out.print(player2.getName()  +  "  POSSEDE  "  +  player2Points  +  "POINTS  " );
            }




            cptTours++;
            this.swapPlayer();
            System.out.println("\n\n");
            
            
            System.out.println("\n\n");

            this.printAllPricesBuilds();

            System.out.println("\n\n");

            
            HasFinishedTurn = false;






        }

    }


    /**Ask to the player wich action he wants to do
     * @param list the listChooser
     * @throws CantMakeThisActionException 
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
            break;
        case "exchange":
            System.out.println("Vous échangez des ressources.\n");
            Exchange3Ressources e3r = new Exchange3Ressources(this);
            this.currentPlayer.act(e3r);
            break;
        case "buysecret":
            System.out.println("Vous achetez une arme secrète.\n");
            BuySecretWeapon bsw = new BuySecretWeapon(this);
            this.currentPlayer.act(bsw);
            break;
        case "army":
            System.out.println("Vous déployez une armée.\n");
            BuildArmy b = new BuildArmy(this);
            this.currentPlayer.act(b);
            break;
        case "camp":
            System.out.println("Vous faites evoluez en camp.\n");
            UpgradeArmyInCamp uac = new UpgradeArmyInCamp(this);
            this.currentPlayer.act(uac);
            break;
        case "port":
            System.out.println("Vous construisez un port.\n");
            BuildPortAres bpa = new BuildPortAres(this);
            this.currentPlayer.act(bpa);
            break;
        case "base":
            System.out.println("Vous déployez des guerriers.\n");
            PutWarriorInArmyInCamp pwa = new PutWarriorInArmyInCamp(this);
            this.currentPlayer.act(pwa);
            break;
        case "warrior":
            System.out.println("Vous achetez 5 guerriers.\n");
            Add5WarriorInStock add5 = new Add5WarriorInStock(this);
            this.currentPlayer.act(add5);
            break;
        case "attack":
            System.out.println("Vous attaquez un voisin.\n");
            AttackNeighbor an = new AttackNeighbor(this);
            this.currentPlayer.act(an);
            break;
        default:
            System.out.println("Action inconnue.\n");
            break;
    }

    }


    


    /**Ask to the player wich action he wants to do
     * @param list the listChooser
     * @throws CantMakeThisActionException 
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
                break;
            case "buyrobber":
                System.out.println("Vous achetez un voleur.");

                
                this.currentPlayer.act(new BuyRobber(this));
                break;
            case "farm":
                System.out.println("Vous construisez une ferme.");
                this.currentPlayer.act(new BuildFarm(this));
                break;
            case "upgrade":
                System.out.println("Vous faites évoluer une ferme en exploitation.");
                this.currentPlayer.act(new UpgrateFarmInExploitation(this));
                break;
            case "exchange3":
                System.out.println("Vous échangez 3 ressources sans port.");
                this.currentPlayer.act(new Exchange3Ressources(this));
                break;
            case "port":
                System.out.println("Vous construisez un port.");
                this.currentPlayer.act(new BuildPortDemeter(this));
                break;
            case "exchangePort":
                System.out.println("Vous échangez des ressources via un port.");
                this.currentPlayer.act(new ExchangeRessourcesViaPort(this));
                break;
            case "robber":
                System.out.println("Vous jouez le voleur.");
                this.currentPlayer.act(new PlayRobber(this));
                break;
            default:
                System.out.println("Action non reconnue.");
                break;
        }

        
    }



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
     * @param player the player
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