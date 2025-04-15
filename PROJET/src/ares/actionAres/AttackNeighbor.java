package ares.actionAres;



import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

import ares.*;
import ares.buildingAres.*;
import util.*;
import util.listChooser.ListChooser;


public class AttackNeighbor implements Action {
    
    private GameManager gManager;
   
    public AttackNeighbor(GameManager gManager){
        this.gManager = gManager;
   
    }
    
    /**
     * makes the action
     * @throws CantMakeThisActionException if the player tries to enter a wrong position considering the rules of the game and grid size
     */
    public void act() throws CantMakeThisActionException{

        ListChooser list = this.gManager.getConsoleChoose();

        try {
            MilitaryBuilding PlayerCampOrArmy = this.ObtainPlayerBuildingWantedAtPosition(list);
            Building EnemyCampOrArmy = this.ObtainEnemyPlayerBuildingAtPosition(PlayerCampOrArmy, list);

            int CurrentPlayerDiceScore = this.getDiceScore(PlayerCampOrArmy, this.askForUseOfSecretWeapon(list), this.gManager.getCurrentPlayer());
            int EnemyPlayerDiceScore = this.getDiceScore(EnemyCampOrArmy, false, this.gManager.getOtherPlayer());

            this.exectuteAttack(CurrentPlayerDiceScore, EnemyPlayerDiceScore, PlayerCampOrArmy, EnemyCampOrArmy);
        } catch (CantMakeThisActionException e) {
            System.out.println("Erreur lors de l'attaque : " + e.getMessage());
        }
    }



    /**
     * exectues the attack
     * @param CurrentPlayerDiceScore the dice score of the current player
     * @param EnemyPlayerDiceScore  the enemy player dice score
     * @param PlayerBuilding Current player building
     * @param EnemyBuilding Enemy Player building 
     */
    private void exectuteAttack(int CurrentPlayerDiceScore,int EnemyPlayerDiceScore,MilitaryBuilding PlayerBuilding,Building EnemyBuilding){
        PlayerAres CurrentPlayer = (PlayerAres)this.gManager.getCurrentPlayer();
        PlayerAres EnemyPlayer = (PlayerAres)this.gManager.getOtherPlayer();
        PlayerAres Looser = (CurrentPlayerDiceScore>=EnemyPlayerDiceScore) ? EnemyPlayer:CurrentPlayer;
        PlayerAres Winner = (CurrentPlayerDiceScore>=EnemyPlayerDiceScore) ? CurrentPlayer:EnemyPlayer;

        System.out.println("le joueur : " + Winner.getName()  + " a gagné " + ((CurrentPlayerDiceScore >= EnemyPlayerDiceScore) ? CurrentPlayerDiceScore : EnemyPlayerDiceScore) + " a " + ((CurrentPlayerDiceScore < EnemyPlayerDiceScore) ? CurrentPlayerDiceScore : EnemyPlayerDiceScore));

        Building AttackedBuilding  = (CurrentPlayerDiceScore>=EnemyPlayerDiceScore) ? EnemyBuilding : PlayerBuilding;

       if(AttackedBuilding instanceof PortAres){
          this.gManager.deleteBuildingAtPosition(AttackedBuilding.getPosition().getX(), AttackedBuilding.getPosition().getY(), Looser);
          System.out.println("Le port du joueur " + Looser.getName() + " a été détruit.");
       }

       else if(AttackedBuilding instanceof MilitaryBuilding){
            MilitaryBuilding military = (MilitaryBuilding)AttackedBuilding;
            if(military.getWarriorNumber() == 1){
                this.gManager.deleteBuildingAtPosition(military.getPosition().getX(), military.getPosition().getY(), Looser);
                System.out.println("Le bâtiment du joueur " + Looser.getName() + " a été détruit.");
            }
            else{
                military.setWarriorValue(military.getWarriorNumber()-1);
                System.out.println("Le bâtiment du joueur " + Looser.getName() + " a perdu un warrior.");
            }
       }





    }


    /**
     * asks for the use of the secret weapon to the player
     * @return true if the player wants to use the secret weapon
     * @throws CantMakeThisActionException if the players tries to enter a wrong value
     */
    private boolean askForUseOfSecretWeapon(ListChooser list) throws CantMakeThisActionException{
        boolean WantToUseSecretWeapon = false;
        PlayerAres currentPlayer = ((PlayerAres)this.gManager.getCurrentPlayer());

        if(currentPlayer.getHasSecretWeapon()){
            List<String> reponses = Arrays.asList("oui","non");
            String answer = "Voulez vous utilisez l'arme secrete";
            for(int i=0;i<reponses.size();i++){
                System.out.println((i+1)+"."+reponses.get(i));
            }
            String res = list.choose(answer, reponses);
            if(res.equals("oui")){
                currentPlayer.setSecretWeaponValueto(false);
                WantToUseSecretWeapon =true;
                System.out.println("\nle joueur a decidé d'utiliser l'arme secrete ");
            }
            else{
                System.out.println("\nle joueur a decidé de ne pas utiliser l'arme secrete ");
            }

        }
        return WantToUseSecretWeapon;





    }


    /**
     * asks for the building position the player wants to engage
     * @return the building at the position
     * @throws CantMakeThisActionException if the player tries to enter a wrong position or if the position do not contain a camp or amy that belongs to the player
     */
    private MilitaryBuilding ObtainPlayerBuildingWantedAtPosition(ListChooser list) throws CantMakeThisActionException{
        List<MilitaryBuilding> playerBuildings = new ArrayList<>();
        for (Building b : this.gManager.getCurrentPlayer().getBuildings()) {
            if (b instanceof Camp || b instanceof Army) {
                playerBuildings.add((MilitaryBuilding) b);
            }
        }
    
        if (playerBuildings.isEmpty()) {
            throw new CantMakeThisActionException("Vous n'avez aucun bâtiment militaire.");
        }

        System.out.println("Voici vos bâtiments militaires :");

        for(int i=0;i<playerBuildings.size();i++){
            System.out.println((i+1)+". "+playerBuildings.get(i).getType()+ " en position ("+playerBuildings.get(i).getPosition().getX()+","+playerBuildings.get(i).getPosition().getY()+")");
        }
    
        MilitaryBuilding wantedBuilding = list.choose("Choisissez un bâtiment militaire :", playerBuildings);
        return wantedBuilding;



    }



    /**
     * provide a random value considering the rules of the game 
     * @param PlayerCampOrArmy the player camp or amry the player engaged
     * @param WantToUseSecretWeapon the value wether the player wants to use the secret weapon or not (gives another dice to the player if true)
     * @player the player that is getting dice score assigned to 
     * @return the score 
     */
    private int getDiceScore(Building building,boolean WantToUseSecretWeapon, Player player){
        int CountCurrentPlayerDices = 0;
        Random dice = new Random();
        System.out.println("Score pour le joueur " + player.getName() + " avec bâtiment en position : ("+building.getPosition().getX()+","+building.getPosition().getY()+")");
    
        // Si c’est un bâtiment militaire, utiliser les guerriers
        if (building instanceof MilitaryBuilding) {
            MilitaryBuilding military = (MilitaryBuilding) building;
            System.out.println("Nombre de guerriers : " + military.getWarriorNumber());
            if(military.getWarriorNumber() >= 1) CountCurrentPlayerDices++;
            if(military.getWarriorNumber() >= 4) CountCurrentPlayerDices++;
            if(military.getWarriorNumber() >= 8) CountCurrentPlayerDices++;
        }
        else if (building instanceof PortAres) {
            int x = building.getPosition().getX();
            if(x<=0) x = 1;
            CountCurrentPlayerDices = dice.nextInt(x) + 1;

           
        }
    
        if(WantToUseSecretWeapon) {
            CountCurrentPlayerDices++;
        }

<<<<<<< HEAD
        int total = 0;
    for (int i = 0; i < CountCurrentPlayerDices; i++) {
        int roll = dice.nextInt(6) + 1;
        System.out.print(roll + " + ");
        total += roll;
=======
        
        int cpt = 0;

        System.out.print("compte  des  dés  :  ");
        for (int i = 0;i<CountCurrentPlayerDices;i++){
            int nbr = dice.nextInt(6) + 1;
            System.err.print(nbr);
            if(!(i  ==  CountCurrentPlayerDices-1)){
                System.out.print(" + ");
            }
            
            cpt += nbr;

        }
        System.err.print("  =  "  +  cpt);
        System.out.println("\n");
        return cpt;
>>>>>>> bcf3bdb88a8e96b7a6de465188666ee4a775363e
    }
    System.out.println("0");

    return total;
}




   
    
    /**
     * gets the positions of the army or camp the player wants to attack
     * @param building the building that current player decided to engage
     * @return the enemy MilitaryBuilding that is getting attacked  
     * @throws CantMakeThisActionException if the players tries to enter a position that does not contain an enemy cammp or amy or is out of tab
     */
    private Building ObtainEnemyPlayerBuildingAtPosition(MilitaryBuilding building, ListChooser list) throws CantMakeThisActionException{
        System.out.println("Voici les bâtiments ennemis adjacents à votre position :");

        // Récupérer les positions adjacentes aux bâtiments ennemis
        List<Position> validEnemyPositions = new ArrayList<>();

        for(Position pos : this.getAdjacentEnemyPositions(building)){
            Island enemyIsland = this.gManager.getBoard().getIslandAtPostion(pos.getX(), pos.getY());
            Building enemy = enemyIsland.getBuilding();
            if (enemy instanceof Camp || enemy instanceof Army) {
                validEnemyPositions.add(pos);
            }
            else if(enemy instanceof PortAres){
                if(building.getDimension() >= 5){
                    validEnemyPositions.add(pos);
                }
                else{
                    throw new CantMakeThisActionException("Vous devez avoir au moins 5 warriors pour attaquer un port.");
                }
            }

        }

        if(validEnemyPositions.isEmpty()){
            throw new CantMakeThisActionException("Aucun bâtiment ennemi adjacent trouvé.");
        }

        for (int i = 0; i < validEnemyPositions.size(); i++) {
            Position pos = validEnemyPositions.get(i);
            Island ile = this.gManager.getBoard().getIslandAtPostion(pos.getX(), pos.getY());
            Building enemyBuilding = ile.getBuilding();
            System.out.println((i + 1) + ". (" + pos.getX() + "," + pos.getY() + ") a une "+enemyBuilding.getType());
        }
    
        String res = "Veuillez choisir une position ennemie à attaquer par son numéro :";
        Position selectedPosition = list.choose(res, validEnemyPositions);
    
        Island selectedIsland = this.gManager.getBoard().getIslandAtPostion(selectedPosition.getX(), selectedPosition.getY());
        Building selectedBuilding = selectedIsland.getBuilding();
        if (selectedBuilding == null) {
            throw new CantMakeThisActionException("Aucun bâtiment ennemi trouvé à cette position.");
        }
        // Vérifier si le bâtiment est un port
        if (selectedBuilding instanceof PortAres) {
            // Traiter le cas du port
            System.out.println("Vous avez choisi d'attaquer un port.");
        }
       
       
        if (!(selectedBuilding instanceof Building)) {
            // Si c'est un port, on retourne une classe spéciale ou on adapte Attack logic
            throw new CantMakeThisActionException("Le port ne peut pas être attaqué comme un bâtiment militaire.");
        }
    
        return selectedBuilding;
    


   




    }




    /**
     * method that helps getting positions from player
     * @param build the building
     * @return the  position player wanted 
     */
    private Position ObtainPlayerWantedPosition(MilitaryBuilding build, ListChooser list) throws CantMakeThisActionException{

        List<Position> poses = this.getAdjacentEnemyPositions(build);

        if(poses.isEmpty()){
            throw new CantMakeThisActionException("Aucun bâtiment ennemi adjacent");
        }

        System.out.println("Voici les positions valides pour attaquer : ");
        for(int i=0;i<poses.size();i++){
            Position test = poses.get(i);
            System.out.println((i+1)+". ("+test.getX()+","+test.getY()+")");
        }
        String res = "Veuillez choisir une position d'attaque par son nemuro :";
        Position pos = list.choose(res, poses);

        return pos;



    }


    /**
     * provide the name of the action
     * @return the name of the action
     */
    public String getActionName() {

        return "AttackNeighbor FREE";

    }


    /**return the list of other player's buildings
     * @param building the building to compare if the other player is around
     * @return the list of the other player's building
     */
    private List<Position> getAdjacentEnemyPositions(MilitaryBuilding building) {
    List<Position> adjacentPositions = new ArrayList<>();
    Position buildingPosition = building.getPosition();

   
    Direction[] directions = Direction.values();

   
    for (Direction d : directions) {
        Position adjacentPosition = new Position(buildingPosition.getX() + d.getDirX(), buildingPosition.getY() + d.getDirY());
        
        
        if (this.isEnemyBuildingAtPosition(adjacentPosition) && this.gManager.getBoard().isValidPosition(adjacentPosition.getX(), adjacentPosition.getY())) {
            adjacentPositions.add(adjacentPosition);
        }
    }

    return adjacentPositions;
}









    /**return true if the other player has a building at this position
     * @param p the position to test
     * @return true if the other player has a building at this position
     */
    private boolean isEnemyBuildingAtPosition(Position p) {
    for (Building b : this.gManager.getOtherPlayer().getBuildings()) {
        if (b.getPosition().equals(p)) {
            return true;
        }
    }
    return false; 
}


 
 







}
