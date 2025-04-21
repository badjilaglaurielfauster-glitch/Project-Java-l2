package demeter.actionDemeter;

import java.util.*;


import demeter.PlayerDemeter;
import demeter.buildingDemeter.PortDemeter;
import util.*;
import util.listChooser.ListChooser;

public class BuildPortDemeter implements Action {

    private GameManager g;
  

    public BuildPortDemeter(GameManager g){
        this.g = g;
       
    }

    @Override
    public String getActionName() {
       return "Construire un port (cout : 1 blé, 2 moutons)";
    }


     /**return the position choosen by the player
     * @param list the listChooser
     * @return the position choosen by the player
     */
    public Position choosePosition(ListChooser list){
        List<Position> poses = this.g.gePositionsForPort();

        if(poses.isEmpty()){
            return null;
        }

        System.out.println("===Choisissez une position pour le port :");
        for(int i=0;i<poses.size();i++){
            Position test = poses.get(i);
            System.out.println("[ "+(i+1)+"- "+"("+test.getX()+","+test.getY()+")");

        }

        String res = "Selectionnez une numero de votre choix :";
        Position pos = list.choose(res, poses); 
        return pos;

   }






   
    @Override
    public void act() throws CantMakeThisActionException {

        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WHEAT, 1);
        cost.put(Ressources.SHEEP, 2);

        PlayerDemeter p1 = (PlayerDemeter) this.g.getCurrentPlayer();

        if (!p1.hasEnoughMoney(cost)) {
            throw new CantMakeThisActionException("Pas assez de ressources pour la construction du port");
        }

        
        ListChooser list =this.g.getConsoleChoose();

        Position pos = this.choosePosition(list);

        if(pos==null){
            throw new CantMakeThisActionException ("Aucune possibilité de construction ici la position choisie est invalide");
        }

        try {

            PortDemeter port = new PortDemeter(pos);
            port.setPosition(pos);
            port.setOwner(p1);
            this.g.setBuildingAtPosition(port, pos.getX(), pos.getY());
            p1.addBuilding(port);
            p1.spendRessources(cost);
            System.out.println("Port construit avec succes");
            


        } catch (Exception e) {
           throw new CantMakeThisActionException("Erreur lors de la creation du port");
        }



    }
        
    }

   

