package util;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;



public abstract class Player {
    protected String name;
    protected List<Building> buildings;
    protected Map<Ressources, Integer> resources;
    protected List<Action> actions;
    /**
     * Constructor for the Player class.
     * Initializes a player with a name, an empty list of buildings, an empty resource map,
     * and an empty list of actions.
     *
     * @param name The name of the player.
     */ 


public Player(String name) {
        this.name = name;
        this.buildings = new ArrayList<>();
        this.resources = new HashMap<>();
        this.actions = new ArrayList<>();
    }  
    /**
     * Returns the name of the player.
     *
     * @return The name of the player as a String.
     */

public String getName() {
        return name;
    }


    /**return the list of buildings for this player
     * @return the list of buidldings for this player
     */
    public List<Building> getBuildings(){
        return this.buildings;
    }



    /**
     * Adds a quantity of resources to the player.
     * If the resource already exists, the quantity is increased.
     *
     * @param res The resource to add.
     * @param quantity The quantity of the resource to add.
     */


public void addRessource(Ressources res, int quantity) {
        int currentQuantity = 0;
        if (resources.containsKey(res)) {
            currentQuantity = resources.get(res);
        }
        resources.put(res, currentQuantity + quantity);
    }
    
    /**
     * Retrieves the amount of a specific resource the player has.
     *
     * @param res The resource to check the amount of.
     * @return The quantity of the resource, or 0 if the player does not have that resource.
     */


public int recolte(Ressources res) {
        if (resources.containsKey(res)) {
            return resources.get(res);
        }
        return 0;
    }

        /**
     * Removes a quantity of resources from the player.
     * If the quantity becomes zero or negative, the resource is removed from the map.
     *
     * @param res The resource to remove.
     * @param quantity The quantity of the resource to remove.
     */

public void removeResource(Ressources res, int quantity) {
        if (resources.containsKey(res)) {
            int currentQuantity = resources.get(res);
            resources.put(res, currentQuantity - quantity);
            if (resources.get(res) <= 0) {
                resources.remove(res);
            }
        }
}

    /**
     * Adds a building to the player's list of buildings.
     *
     * @param bat The building to add.
     */ 

public void addBuilding(Building bat) {
        buildings.add(bat);
    }

    /**
     * Removes a building from the player's list of buildings.
     *
     * @param bat The building to remove.
     */

public void removeBuilding(Building bat) {
        buildings.remove(bat);
    }

     /**
     * Adds an action to the player's list of actions.
     *
     * @param action The action to add.
     */

public void addAction(Action action) {
        actions.add(action);
    }

    /**
     * Abstract method for the player to perform an action. This method must be implemented
     * by classes that extend Player.
     *
     * @param action The action the player will perform.
     */
    public void act(Action action) throws CantMakeThisActionException{

        try{
            action.act();

        }
        catch(CantMakeThisActionException e){
            System.out.println("Impossible d'effectuer l'action : " + e.getMessage());
        }

    }



    /**return true if the player has enough ressources for doing this action
     * @param cost the cost of this action
     * @return true if the ^player has enough ressources to do this action
     */
    public boolean hasEnoughMoney(Map<Ressources,Integer> cost){

        for(Map.Entry<Ressources,Integer> entry : cost.entrySet()){
            Ressources res = entry.getKey();
            int amount = entry.getValue();

            if (resources.getOrDefault(res, 0) < amount) {
                return false; 
            }
        }
    
    return true;
    }

    /**spend all the ressources player needs for this action 
     * @param cost the cost of this action
     */
    public void spendRessources(Map<Ressources,Integer> cost){
        for(Map.Entry<Ressources, Integer> entry : cost.entrySet()) {
            removeResource(entry.getKey(), entry.getValue());
        }
    }
}




