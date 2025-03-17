package ares.actionAres;

import java.util.*;

import ares.PlayerAres;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;
import util.*;

public class PutWarriorInArmyInCamp implements Action {

    private GameManager g;
    private Scanner scanner;

    public PutWarriorInArmyInCamp(GameManager g){
        this.g =g;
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

    /**
     * return the position warriors in an army or camp
     * @return the position warriors in an army or camp
     */
    public void act() throws CantMakeThisActionException {
        PlayerAres p1 = (PlayerAres) this.g.getCurrentPlayer();
        int nb_warr;
        System.out.println("Veuillez entrez une position dans le plateau");

        Position pos = this.getPosition();

        if (pos != null){

            Island ile = this.g.getBoard().getIsland(pos);

            if(ile.getBuilding() != null){
                Building build = ile.getBuilding();

                if(build instanceof Army){
                    
                    System.out.println("Combien de joueurs voulez vous ajoutez a cet armée (n'oubliez pas les regles)");
                    String input = this.scanner.nextLine();
                    nb_warr = Integer.parseInt(input);

                    try{
                        if(build.getDimension()+ nb_warr>5){
                            System.out.println("Une armée ne peut avoir plus de 5 guerriers");
                        }
                        p1.addWarriorToBuilding(pos, nb_warr);
                    }
                    catch(NumberFormatException e){
                        System.out.println("Ajout des guerriers annulé, erreur dans le respect des regles: " + e.getMessage());

                    }

                }
                else{
                    
                    System.out.println("Combien de joueurs voulez vous ajoutez a ce camp ?");
                    String input = scanner.nextLine();
                   
                    nb_warr = Integer.parseInt(input);
                    p1.addWarriorToBuilding(pos, nb_warr);

                }


            
            
            
            }
            }



        }
        
    

    @Override
    /**return the position warriros in army or camp 
     * @return the position warriors in army or camp 
     */
    public String getActionName(){
        return "Positionnez des guerriers dans une armée ou un camp (Free)";
    }
    
}
