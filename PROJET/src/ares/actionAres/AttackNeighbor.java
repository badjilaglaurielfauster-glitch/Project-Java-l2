package ares.actionAres;


import java.util.Random;
import java.util.Scanner;
import ares.*;
import ares.buildingAres.*;
import ares.buildingAres.Army;
import util.*;


public class AttackNeighbor implements Action {
    
    private GameManager gManager;

    public AttackNeighbor(GameManager gManager){
        this.gManager = gManager;
    }

    public void act() throws CantMakeThisActionException{
        
        Scanner scanner = new Scanner(System.in);

        Building PlayerCampOrArmy  = null;
        Building bP = this.ObtainPlayerBuildingWantedAtPosition();
        if(bP instanceof Camp) {
            PlayerCampOrArmy = (Camp) bP;
            PlayerCampOrArmy = (Camp)PlayerCampOrArmy;
        }
        else{
            PlayerCampOrArmy = (Army)bP;
            PlayerCampOrArmy = (Army) PlayerCampOrArmy;
        }  

        Building EnemyCampOrArmy = this.ObtainEnemyPlayerBuildingAtPosition(PlayerCampOrArmy);
        
        Building bE = this.ObtainPlayerBuildingWantedAtPosition();
        if(bE instanceof Camp) {
            EnemyCampOrArmy = (Camp) bE;
            EnemyCampOrArmy = (Camp) EnemyCampOrArmy;
        }
        else {
            EnemyCampOrArmy = (Army)bE;
            EnemyCampOrArmy = (Army) EnemyCampOrArmy;
        }


        int CountCurrentPlayerDices = 0;
        Random dice = new Random();

        if(PlayerCampOrArmy instanceof Camp && ((Camp)PlayerCampOrArmy).getWarriorNumber()>=1){
            CountCurrentPlayerDices+=1;
        }
        else if(PlayerCampOrArmy instanceof Army && ((Army)PlayerCampOrArmy).getWarriorNumber()>=1){
            CountCurrentPlayerDices+=1;
        }

        if(PlayerCampOrArmy instanceof Camp && ((Camp)PlayerCampOrArmy).getWarriorNumber()>=4){
            CountCurrentPlayerDices+=1;
        }
        else if(PlayerCampOrArmy instanceof Army && ((Army)PlayerCampOrArmy).getWarriorNumber()>=4){
            CountCurrentPlayerDices+=1;
        }

        if(PlayerCampOrArmy instanceof Camp && ((Camp)PlayerCampOrArmy).getWarriorNumber()>=8){
            CountCurrentPlayerDices+=1;
        }
        else if(PlayerCampOrArmy instanceof Army && ((Army)PlayerCampOrArmy).getWarriorNumber()>=8){
            CountCurrentPlayerDices+=1;
        }

        

        PlayerAres currentPlayer = (PlayerAres)this.gManager.getCurrentPlayer();
        boolean WantToUseSecretWeapon = false;
        if(currentPlayer.getHasSecretWeapon()){
            System.out.println("voulez vous utiliser votre arme secrete 1 pour oui , 0 pour non");
            int yesOrNo = scanner.nextInt();
            if (yesOrNo == 1) {
                WantToUseSecretWeapon = true;
            }
            else if (yesOrNo == 0){
            }
            else {
                throw new CantMakeThisActionException("il faut entrer un nombre entre 1 et 0");
            }
        }

        if (WantToUseSecretWeapon) {
            CountCurrentPlayerDices+=1;
        }


        
    }

    private Building ObtainPlayerBuildingWantedAtPosition() throws CantMakeThisActionException{
        System.out.println("quelle Armée ou Camp voulez vous engager? ecrivez la position");
        Scanner scanner = new Scanner(System.in);
        Position WantedPosition = ObtainPlayerWantedPosition(scanner);
        boolean HasCampAtThisPosition = false;
        Building WantedBuilding = null;
        for (Building b : this.gManager.getCurrentPlayer().getBuildings()) {
            if (b.getPosition().equals(WantedPosition) && (b instanceof Camp || b instanceof Army)){
                HasCampAtThisPosition = true;
                
                if (b instanceof Camp) {
                    WantedBuilding = (Camp)b;
                }
                else {
                    WantedBuilding = (Army)b;
                }
                break;
            }
        }
        if (!HasCampAtThisPosition) {
            throw new CantMakeThisActionException("you don't have a Camp a this position");
        }
        return WantedBuilding;
    }


    private Building ObtainEnemyPlayerBuildingAtPosition(Building building) throws CantMakeThisActionException{
        System.out.println("quelle Armée ou Camp voulez vous attaquer? ecrivez la position");
        Scanner scanner = new Scanner(System.in);
        Position WantedEnemyPosition = ObtainPlayerWantedPosition(scanner);
        boolean HasEnemyCampAtThisPosition = false;
        boolean isValidPosition = false;
        Building WantedEnemyBuilding = null;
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
                
                if (b instanceof Camp) {
                    WantedEnemyBuilding = (Camp)b;
                }
                else {
                    WantedEnemyBuilding = (Army)b;
                }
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

    }
}
