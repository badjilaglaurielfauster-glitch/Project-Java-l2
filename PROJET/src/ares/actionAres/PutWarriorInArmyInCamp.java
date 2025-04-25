package ares.actionAres;

import java.util.*;

import ares.PlayerAres;
import ares.buildingAres.Army;
import ares.buildingAres.Camp;
import util.*;
import util.listChooser.ListChooser;

public class PutWarriorInArmyInCamp implements Action {

    private GameManager g;
  

    public PutWarriorInArmyInCamp(GameManager g){
        this.g =g;
   
    }

    /**Ask to the player if he wants to add warriors to Army or a Camp
     * @param list the listChooser
     * @return his answer
     */
    public String chooseBuildingType(ListChooser list){
        List<String> options = Arrays.asList("Armée", "Camp");
        System.out.println("Ou voulez ajouter les guerriers :");
        for(int i=0;i<options.size();i++){
            System.out.println("[ "+(i+1)+"- "+ options.get(i)+" ]");
        }
        String res ="";
        String result = list.choose(res, options);
        return result;
    }


    /**return the list of position with building who match with the type of player choices
     * @param list the listChooser
     * @return the list of position
     */
    public List<Position> TakePositions(ListChooser list){

        String type = this.chooseBuildingType(list);
        
        Class<?> buildingClass;
        if (type.equals("Armée")) {
            buildingClass = Army.class;
        } else if (type.equals("Camp")) {
            buildingClass = Camp.class;
        } else {
            System.out.println("Choix invalide.");
            return new ArrayList<>(); 
        }


        List<Position> allpositions = this.g.getPositionByType(buildingClass);
        PlayerAres p1 = (PlayerAres) this.g.getCurrentPlayer();

        List<Position> positions = new ArrayList<>();
        for (Position p : allpositions) {
            Island island = this.g.getBoard().getIsland(p);
            if (island.getBuilding().getOwner() == p1) {
                positions.add(p);
            }
        }
        if (positions.isEmpty()) {
            System.out.println("Aucune position disponible pour ajouter des guerriers.");
            return new ArrayList<>(); 
        }

        System.out.println("===Choisissez une position pour ajouter des guerriers===");
        for (int i = 0; i < positions.size(); i++) {
            Position test = positions.get(i);
            System.out.println("[ " + (i + 1) + ". - " + "(" + test.getX() + "," + test.getY() + ")" + " - Guerriers : " + this.g.getBoard().getBuildingAtPosition(test).getDimension() + " ]");
        }
        return positions;

        

    }


    /**return the position choosen by the user
     * @param list the listchooser
     * @return the selected position
     */
    Position choosePosition(ListChooser list){

        List<Position> poses = this.TakePositions(list);

        if(poses.isEmpty()){
            System.out.println("Aucune position disponible pour ajouter des guerriers.");
            return null;
        }

        String res = "Choisissez une position";
        Position pos = list.choose(res, poses);
        return pos;


    }


    /**ask to the player how many players he wants to add
     * @param list the listChooser
     * @param building the building where warriors will be added
     * @return the valid number of warriors to add
     */
    public int askWarrior(Building building, ListChooser list) {
        PlayerAres p1 = (PlayerAres) this.g.getCurrentPlayer();
        int max;
        if (building instanceof Army) {
            max = 5 - building.getDimension();
            if (max <= 0) {
                System.out.println("Cette armée est déjà complète (5 guerriers maximum).");
                return 0;
            }
        } else if (building instanceof Camp) {
            max = p1.getWarrior();
        } else {
            return 0;
        }
    
        if (max <= 0) {
            System.out.println("Vous n'avez pas de guerriers disponibles.");
            return 0;
        }
    
        System.out.println("Entrez un nombre de guerriers à ajouter (maximum " + max + ")");
        List<Integer> trucs = new ArrayList<>();
        for (int i = 1; i <= max; i++) {
            trucs.add(i);
        }
        for (int i = 0; i < trucs.size(); i++) {
            System.out.println((i + 1) + ". " + trucs.get(i));
        }
        return list.choose("Choisissez (numéro)", trucs);
    }
   
    @Override

    /**
     * return the position warriors in an army or camp
     * @return the position warriors in an army or camp
     */
    public void act() throws CantMakeThisActionException {
        PlayerAres p1 = (PlayerAres) this.g.getCurrentPlayer();


        ListChooser list = this.g.getConsoleChoose();

        Position pos = this.choosePosition(list);

        if(pos == null){
            throw new CantMakeThisActionException("Action annulée aucune position pour ce type de batiment");
        }

        Building building = this.g.getBoard().getBuildingAtPosition(pos);

        if (building == null) {
            throw new CantMakeThisActionException("Erreur : aucun bâtiment trouvé sur cette position !");
            
        }

        int nbWar = this.askWarrior(building, list);
        if (nbWar > 0) {
            p1.addWarriorToBuilding(pos, nbWar);
            System.out.println(nbWar + " guerriers ajoutés à la position " + "("+pos.getX() + "," + pos.getY() + ")");
            System.out.println("Il vous reste " + p1.getWarrior() + " guerriers.");
            System.out.println("Il y a " + building.getDimension() + " guerriers dans le bâtiment.");
        }
        else {
            System.out.println("Ajout annulé.");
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
