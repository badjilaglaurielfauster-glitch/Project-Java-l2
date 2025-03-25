package demeter.actionDemeter;

import java.util.*;


import demeter.PlayerDemeter;
import demeter.buildingDemeter.PortDemeter;
import util.*;

public class BuildPortDemeter implements Action {

    private GameManager g;
  

    public BuildPortDemeter(GameManager g){
        this.g = g;
       
    }

    @Override
    public String getActionName() {
       return "Construire un port (cout : 1 blé, 2 moutons)";
    }
    
    /**return the position given by the player
     * @param scanner the scanner used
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
    public void act() throws CantMakeThisActionException {

        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WHEAT, 1);
        cost.put(Ressources.SHEEP, 2);

        PlayerDemeter p1 = (PlayerDemeter) this.g.getCurrentPlayer();

        if (!p1.hasEnoughMoney(cost)) {
            System.out.println("Vous n'avez pas assez de ressources.");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        Position pos = getPosition(scanner);
        if (pos == null) return;

        try {
            PortDemeter port = new PortDemeter(pos);
            this.g.setBuildingAtPosition(port, pos.getX(), pos.getY());
            p1.addBuilding(port);
            port.setOwner(p1);
            p1.spendRessources(cost);
            System.out.println("Le port a été construit à la position : (" + pos.getX() + ", " + pos.getY() + ")");
        } catch (Exception e) {
            throw new CantMakeThisActionException("Le port ne peut pas être construit ici");
        }
    }


        
    }

   

