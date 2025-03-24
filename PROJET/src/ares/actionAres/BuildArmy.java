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

        System.out.println("Entrez deux nombres separé par un espace : ");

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





    @Override
    /**the player acts this action
     * @throws CantMakeThisActionException
     */
    public void act() throws CantMakeThisActionException {
        
        
        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.SHEEP,1);
        cost.put(Ressources.WHEAT,1);

        PlayerAres p1 =  (PlayerAres)this.g.getCurrentPlayer();

        if(p1.hasEnoughMoney(cost)&& p1.getWarrior()>0){
           
            System.out.println("Selectionnez une position dans le plateau (deux nombres separés par un espace)");

            Position pos = this.getPosition();

            if(pos != null){

                System.out.println("Combien de guerriers voulez vous dans cette armée? (Max 5)");

                String input = scanner.nextLine();
                int nb_warr;

                try {
                    nb_warr = Integer.parseInt(input);
                    if (nb_warr < 1 || nb_warr > 5) {
                        System.out.println("Erreur : nombre invalide car ne respecte pas les limites du nombres de guerriers dans armée");
                        return;
                    }
                    Army army =  new Army(nb_warr);
                    p1.addBuilding(army);
                    army.setOwner(p1);
                    this.g.setBuildingAtPosition(army,pos.getX(),pos.getY());
                    p1.spendRessources(cost);
                } catch (NumberFormatException | WarriorMinimumException e) {
                    System.out.println("Erreur : entrée non valide. Construction annulée.");
                    return;
                }

                
                   

                }
                else{
                    throw new CantMakeThisActionException("Position donnée invalide");
                }
                
            }
            else {
                throw new CantMakeThisActionException("Pas assez de ressource pour l'action");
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
