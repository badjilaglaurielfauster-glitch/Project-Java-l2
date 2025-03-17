package ares.actionAres;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;


import ares.PlayerAres;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;
import util.*;

public class UpgradeArmyInCamp implements Action {
    private GameManager g;
    private Scanner scanner;

    public UpgradeArmyInCamp(GameManager g){
        this.g = g;
        this.scanner = new Scanner(System.in);

}



    
    /**return the position given by the player
     * @return the position given by the player if it's a valid possition
     */
    public Position getPosition(){

        System.out.println("Entrez deux nombres separé par un espace : ");

        String input = this.scanner.nextLine().trim();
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







    @Override
    /** replace an army with a camp 
     * @return replace an army with a camp no matter how many warriors are in the army
     */
    public void act() throws CantMakeThisActionException {

        Map<Ressources, Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,2);
        cost.put(Ressources.ORE,3);

        PlayerAres p1 = (PlayerAres)this.g.getCurrentPlayer();
        
        if(p1.hasEnoughMoney(cost)){

           

            System.out.println("Entrez la position d'une armée a faire evoluer");
           

            Position pos = this.getPosition();

            Island selectedTiles =  this.g.getBoard().getIsland(pos);

            if(selectedTiles.getBuilding() instanceof Army){
                Army army = (Army) selectedTiles.getBuilding();

                if(army.canEvolve() || p1.hasEnoughMoney(cost)){
                    try{
                        Camp camp = (Camp) army.evolve(p1.hasEnoughMoney(cost));
                        p1.removeBuilding(army);
                        this.g.setBuildingAtPosition(camp, pos.getX(), pos.getY());
                        camp.setOwner(p1);
                        p1.addBuilding(camp);
                        p1.spendRessources(cost);

                    }
                    catch (CantEvolveException e) {
                            throw new CantMakeThisActionException("Cette armée ne peut pas evoluer: ");
                  }

                    
                }
            } else {
                throw new CantMakeThisActionException("Il n'y a pas d'armée sur cette case !");
            }
        } else {
                throw new CantMakeThisActionException("Pas assez de ressources !");
        }

            //j'ai modifié la methode evolve pour qu'elle tienne compte du faite qu'un joueur peut faire faire evoluer meme sans 5 guerriers obligatoirement s'il a l'argent



 
            }
        
            

            


            

    



    @Override
    /**return the name of this action
     * @return the name of this action
     */
    public String getActionName() {
        return "positionner des guerriers dans une armée ou un camp ";
    }
    
}

