package ares.actionAres;


import java.util.*;

import ares.PlayerAres;
import ares.buildingAres.PortAres;
import util.*;
import util.listChooser.ListChooser;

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

    
    /**return true if the player has a port
     * @return true if the player has a port
     */
    public boolean hasPort(){
        for(Building b : this.g.getCurrentPlayer().getBuildings()){
            if(b instanceof Port){
                return true;
            }
        }
        return false;
    }






    @Override
    /**the player acts
     * @throws CantMakeThisActionException
     */
    public void act() throws CantMakeThisActionException {

       

        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(Ressources.WOOD,1);
        cost.put(Ressources.SHEEP,2);

        PlayerAres p1 = (PlayerAres) this.g.getCurrentPlayer();
        Board board = this.g.getBoard();

        if(!p1.hasEnoughMoney(cost)){
            throw new CantMakeThisActionException("Pas assez de ressources pour la construction du port");
        }

        ListChooser list =this.g.getConsoleChoose();

        Position pos = this.choosePosition(list);

        if(pos==null){
            throw new CantMakeThisActionException ("Aucune possibilité de construction ici la position choisie est invalide");
        }

        Island target = board.getIsland(pos);

        //logique d'extension

        this.g.DetectAllIslands();
        int nbIsland = this.g.getIslandIdFromTile(target);
        boolean ownsIsland = this.g.doesPlayerOwnIsland(p1, nbIsland);

        if(!ownsIsland){
           
            if(!this.hasPort()){
                throw new CantMakeThisActionException("Tu dois avoir un port sur l'ile pour construire un port");
            }

            if(!this.g.hastwoBuildings(p1)){
                throw new CantMakeThisActionException("Tu dois avoir au moins deux batiments sur l'ile pour construire un port");
            }
        }




        try {

            PortAres port = new PortAres(pos);
            port.setPosition(pos);
            port.setOwner(p1);
            this.g.setBuildingAtPosition(port, pos.getX(), pos.getY());
            p1.addBuilding(port);
            p1.spendRessources(cost);
            System.out.println("Vous avez construit un port");
            


        } catch (Exception e) {
           throw new CantMakeThisActionException("Erreur lors de la creation du port");
        }



    }

}



    
    


