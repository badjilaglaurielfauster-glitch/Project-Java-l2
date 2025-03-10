package ares.actionAres;

import ares.PlayerAres;
import ares.WarriorMinimumException;
import ares.buildingAres.Army;
import util.*;
import java.util.*;

public class BuildArmy implements Action{

    private GameManager g;
    private Scanner scanner;

    public BuildArmy(GameManager g){
        this.g = g;
        this.scanner = new Scanner(System.in);
    }
      
    

    /**return the position given by the player
     * @return the position given by the player
     */
    public Position getPosition(){

        
        int l = -1;
        int c = -1;


        String input = scanner.nextLine();
        String [] li = input.split(" ");
        if(li.length != 2){
            System.out.println("Invalid input. We need two numbers");
            
        }
        try  {
             l = Integer.parseInt(li[0] );
             c = Integer.parseInt(li[1] );

             Position pos = new Position(l, c);

        
        return pos;
            
        } catch (Exception e) {
           System.out.println("Invalid input, we need two numbers");
        }
                return null;

    }





    @Override
    public void act() throws CantMakeThisActionException {
        
        
        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.SHEEP,1);
        cost.put(Ressources.WHEAT,1);

        PlayerAres p1 =  (PlayerAres)this.g.getCurrentPlayer();

        if(p1.hasEnoughMoney(cost)&& p1.getWarrior()>0){
            p1.spendRessources(cost);
            System.out.println("Selectionnez une position dans le plateau (deux nombres separés par un espace)");

            Position pos = this.getPosition();

            if(pos != null){

                System.out.println("Combien de guerriers voulez vous dans cette armée? (Max 5)");

                int nb_warr = scanner.nextInt();

                if(nb_warr < 1 || nb_warr > 5){
                    System.out.println("Le nombre doit etre entre 1 et 5");
                }
                else{
                    try {
                        Army army = new Army(nb_warr);
                        p1.addBuilding(army);
                        this.g.setBuildingAtPosition(army,pos.getX(),pos.getY());
                        System.out.println("Une armée a bien été construite a la position : ("+pos.getX() + "," + pos.getY() + ")" );
                    }
                        
                     catch (Exception e) {
                        System.out.println("Il faut que le nombre de joueurs soit entre 1 et 5");
                        System.out.println("Le batiment doit etre sur une tuile non mer");
                    }
                   

                }
            }

          



        }


        

        
        
    }

    @Override
    /**return the name of this action
     * @return the name of this action with the cost
     */
    public String getActionName() {
       return "Construire une armée (cout : 1 blé, 1 mouton, 1 bois)";
    }
    
}
