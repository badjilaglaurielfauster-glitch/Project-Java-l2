package ares.actionAres;


import java.util.*;

import ares.PlayerAres;
import ares.buildingAres.PortAres;
import util.*;

public class BuildPortAres implements Action{
    private GameManager g;
    
    public BuildPortAres(GameManager g){
        this.g = g;
       
    }


    @Override
    /**return the name of this action
     * @return the name of this action with the cost
     */
    public String getActionName() {
       return "Construire un port(cout : 1 bois, 2 bois)";
    }


    /**return the position given by the player
     * @param scanner scanner that is used 
     * @return the position given by the player
     */
    public Position getPosition(Scanner scanner){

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




    @Override
    /**the player acts
     * @throws CantMakeThisActionException
     */
    public void act() throws CantMakeThisActionException {

        Scanner scanner = new Scanner(System.in);

        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.SHEEP,2);

        PlayerAres p1 = (PlayerAres) this.g.getCurrentPlayer();

        if(p1.hasEnoughMoney(cost)){
            System.out.println("Veuillez entrez une position dans le plateau");
            Position pos = this.getPosition(scanner);

            if(pos != null){
                PortAres port = new PortAres(pos);

                try {
                    this.g.setBuildingAtPosition(port, pos.getX(), pos.getY());
                    p1.addBuilding(port);
                    port.setOwner(p1);
                    p1.spendRessources(cost);
                    System.out.println("Le port a bien été construit à la position : ("+pos.getX() + "," + pos.getY() + ")");

                    
                } catch (Exception e) {
                    throw new CantMakeThisActionException("Le port ne peut pas être construit ici pour raison de catch");
                }


                }
                
            }
            else{
                throw new CantMakeThisActionException("Ressources inssuffisante");
            }
            
        }
      
        


    }



    
    


