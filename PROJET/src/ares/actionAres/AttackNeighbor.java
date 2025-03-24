package ares.actionAres;


import java.sql.Array;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import ares.*;
import ares.buildingAres.*;
import ares.buildingAres.Army;
import util.*;
import ares.*;

public class AttackNeighbor implements Action {
    
    private GameManager gManager;
    private Scanner scanner;
    public AttackNeighbor(GameManager gManager){
        this.gManager = gManager;
        this.scanner = new Scanner(System.in);
    }

    public void act() throws CantMakeThisActionException{
        

        MilitaryBuilding PlayerCampOrArmy  = this.ObtainPlayerBuildingWantedAtPosition();
        
        MilitaryBuilding EnemyCampOrArmy = this.ObtainEnemyPlayerBuildingAtPosition(PlayerCampOrArmy);
        

        int CurrentPlayerDiceScore = this.getDiceScore(PlayerCampOrArmy,this.askForUseOfSecretWeapon());

        int EnemyPlayerDiceScore = this.getDiceScore(EnemyCampOrArmy, false);


        this.exectuteAttack(CurrentPlayerDiceScore, EnemyPlayerDiceScore, PlayerCampOrArmy, EnemyCampOrArmy);
               
    }



    
    private void exectuteAttack(int CurrentPlayerDiceScore,int EnemyPlayerDiceScore,MilitaryBuilding PlayerBuilding,MilitaryBuilding EnemyBuilding){
        PlayerAres CurrentPlayer = (PlayerAres)this.gManager.getCurrentPlayer();
        PlayerAres EnemyPlayer = (PlayerAres)this.gManager.getOtherPlayer();
        PlayerAres Looser = (CurrentPlayerDiceScore>=EnemyPlayerDiceScore) ? EnemyPlayer:CurrentPlayer;
        PlayerAres Winner = (CurrentPlayerDiceScore>=EnemyPlayerDiceScore) ? CurrentPlayer:EnemyPlayer;

        System.out.println("le joueur : " + Winner.getName()  + " a gagné " + ((CurrentPlayerDiceScore >= EnemyPlayerDiceScore) ? CurrentPlayerDiceScore : EnemyPlayerDiceScore) + " a " + ((CurrentPlayerDiceScore < EnemyPlayerDiceScore) ? CurrentPlayerDiceScore : EnemyPlayerDiceScore));

        MilitaryBuilding AttackedBuilding  = (CurrentPlayerDiceScore>=EnemyPlayerDiceScore) ? EnemyBuilding : PlayerBuilding;

        AttackedBuilding = (AttackedBuilding instanceof Camp) ? (Camp)AttackedBuilding : (Army)AttackedBuilding;
        System.out.println(AttackedBuilding.getWarriorNumber());
        if((AttackedBuilding).getWarriorNumber() == 1){
            this.gManager.deleteBuildingAtPosition(AttackedBuilding.getPosition().getX(),AttackedBuilding.getPosition().getY(),Looser);
            
            System.out.println("le batiment en position supprimé" );
            

            
        }
        else{
            AttackedBuilding.setWarriorValue(AttackedBuilding.getWarriorNumber() - 1);
        }
        






    }
    private boolean askForUseOfSecretWeapon() throws CantMakeThisActionException{
        boolean WantToUseSecretWeapon = false;
        PlayerAres currentPlayer = ((PlayerAres)this.gManager.getCurrentPlayer());
        if(currentPlayer.getHasSecretWeapon()){
            System.out.println("voulez vous utiliser votre arme secrete 1 pour oui , 0 pour non");
            int yesOrNo = scanner.nextInt();
            if (yesOrNo == 1) {
                WantToUseSecretWeapon = true;
                currentPlayer.setSecretWeaponValueto(false);
            }
            else if (yesOrNo == 0){
            }
            else {
                throw new CantMakeThisActionException("il faut entrer un nombre entre 1 et 0");
            }
        }

        return WantToUseSecretWeapon;
    }

    private MilitaryBuilding ObtainPlayerBuildingWantedAtPosition() throws CantMakeThisActionException{
        System.out.println("quelle Armée ou Camp voulez vous engager? ecrivez la position");
        
        Position WantedPosition = ObtainPlayerWantedPosition(this.scanner);
        boolean HasCampAtThisPosition = false;
        MilitaryBuilding WantedBuilding = null;
        for (Building b : this.gManager.getCurrentPlayer().getBuildings()) {
            if (b.getPosition().equals(WantedPosition) && (b instanceof Camp || b instanceof Army)){
                HasCampAtThisPosition = true;
                WantedBuilding = (MilitaryBuilding)b;
                break;
            }
        }
        if (!HasCampAtThisPosition) {
            throw new CantMakeThisActionException("you don't have a Camp a this position");
        }
        return WantedBuilding;
    }




    private int getDiceScore(MilitaryBuilding PlayerCampOrArmy,boolean WantToUseSecretWeapon){
        int CountCurrentPlayerDices = 0;
        Random dice = new Random();
        System.out.println(PlayerCampOrArmy.getWarriorNumber());

        if( PlayerCampOrArmy.getWarriorNumber() >=1){
            CountCurrentPlayerDices+=1;
        }
        if(PlayerCampOrArmy.getWarriorNumber()>=4){
            CountCurrentPlayerDices+=1;
        }
        if(PlayerCampOrArmy.getWarriorNumber()>=8){
            CountCurrentPlayerDices+=1;
        }
        

        if(WantToUseSecretWeapon) {
            CountCurrentPlayerDices+=1;
        }


        int cpt = 0;
        for (int i = 0;i<CountCurrentPlayerDices;i++){
            int nbr = dice.nextInt(6) + 1;
            System.out.print(nbr + " + ");
            cpt += nbr;

        }
        System.out.println("+ 0");
        return cpt;
    }

    private MilitaryBuilding ObtainEnemyPlayerBuildingAtPosition(MilitaryBuilding building) throws CantMakeThisActionException{
        System.out.println("quelle Armée ou Camp voulez vous attaquer? ecrivez la position");
        
        Position WantedEnemyPosition = ObtainPlayerWantedPosition(this.scanner);
        boolean HasEnemyCampAtThisPosition = false;
        boolean isValidPosition = false;
        MilitaryBuilding WantedEnemyBuilding = null;
        for (Direction d : Direction.values()){
            if (WantedEnemyPosition.getX() == building.getPosition().getX() + d.getDirX() && WantedEnemyPosition.getY() == building.getPosition().getY() + d.getDirY()){
                isValidPosition = true;
                break;
            }
        }
        if(!isValidPosition){
            throw new CantMakeThisActionException("la position choisie n'est pas adjacente a au camp choisi");
        }
        
        for (Building b : this.gManager.getOtherPlayer().getBuildings()) {
            if (b.getPosition().equals(WantedEnemyPosition) && (b instanceof Camp || b instanceof Army)){

                HasEnemyCampAtThisPosition = true;
                WantedEnemyBuilding = (MilitaryBuilding)b;
                
                
                break;
            }
        }
        if (!HasEnemyCampAtThisPosition) {
            throw new CantMakeThisActionException("enemy dont have a Camp a this position or you are not trying to attack a neibghor Camp");
        }
        return WantedEnemyBuilding;
    }





    private Position ObtainPlayerWantedPosition(Scanner scanner){

        System.out.println("Entrez deux nombres separes par un espace (position) : ");
        String input = scanner.nextLine().trim();
        String [] li = input.split(" ");
        if(li.length != 2){
            System.out.println("Invalid input. We need two numbers");
            return null;
            
        }
        try  {
             int l = Integer.parseInt(li[0] );
             int c = Integer.parseInt(li[1] );

             Position pos = new Position(l, c);

        
        return pos;
            
        } catch (Exception e) {
           System.out.println("Entrez invalide veuillez rentrez deux nombres valides.");
        }
                return null;

    }

    public String getActionName() {

        return "AttackNeighbor FREE";

    }
}
