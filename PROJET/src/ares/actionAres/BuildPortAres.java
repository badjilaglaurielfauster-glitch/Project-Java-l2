package ares.actionAres;


import java.util.*;

import ares.PlayerAres;
import ares.buildingAres.PortAres;
import util.*;

public class BuildPortAres implements Action{
    private GameManager g;
    private Scanner scanner;

    public BuildPortAres(GameManager g){
        this.g = g;
        this.scanner = new Scanner(System.in);
    }


    @Override
    /**return the name of this action
     * @return the name of this action with the cost
     */
    public String getActionName() {
       return "Construire un port(cout : 1 bois, 2 bois)";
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
        cost.put(Ressources.SHEEP,2);

        PlayerAres p1 = (PlayerAres) this.g.getCurrentPlayer();

        if(p1.hasEnoughMoney(cost)){
            System.out.println("Veuillez entrez une position dans le plateau");
            Position pos = this.getPosition();

            if(pos != null){
                PortAres port = new PortAres(pos);

                try {
                    this.g.setBuildingAtPosition(port, pos.getX(), pos.getY());
                    p1.addBuilding(port);
                    System.out.println("Le port a bien été construit à la position : ("+pos.getX() + "," + pos.getY() + ")");

                    
                } catch (Exception e) {
                    throw new CantMakeThisActionException("Le port ne peut pas être construit ici");
                }


                }
            }
        }
      
        


    }



    
    


