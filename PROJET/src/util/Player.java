package util;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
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
        return this.name;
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
        if (this.resources.containsKey(res)) {
            currentQuantity = resources.get(res);
        }
        this.resources.put(res, currentQuantity + quantity);
    }
    
    /**
     * Retrieves the amount of a specific resource the player has.
     *
     * @param res The resource to check the amount of.
     * @return The quantity of the resource, or 0 if the player does not have that resource.
     */


public int recolte(Ressources res) {
        if (this.resources.containsKey(res)) {
            return this.resources.get(res);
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
        if (this.resources.containsKey(res)) {
            int currentQuantity = this.resources.get(res);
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
        if (! this.buildings.contains(bat)){
            this.buildings.add(bat);
    }
}

    /**
     * Removes a building from the player's list of buildings.
     *
     * @param bat The building to remove.
     */ 

public void removeBuilding(Building bat) {
    Iterator<Building> iterator = this.buildings.iterator();
    while (iterator.hasNext()) {
        Building b = iterator.next();
        if (b.getPosition().equals(bat.getPosition())) {
            iterator.remove(); 
            return;
        }
    }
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
     * @throws CantMakeThisActionException if the player tries to enter a position or a number that does not respect game rules
     */
    public abstract void act(Action action) throws CantMakeThisActionException;



    /**Display the ressources for the player
     * if he doesn't have anymore display a message
     */
    public void displayResources() { 
        if (this.resources.isEmpty()) {
            System.out.println("Aucune ressource disponible.");
            return;
        }
        System.out.println("Ressources du joueur :");
        for (Map.Entry<Ressources, Integer> entry : this.resources.entrySet()) {
            System.out.println("- " + entry.getKey() + " : " + entry.getValue());
        }}


        /**Display the list of buildings for this player */
        public void displayBuildings(){
            
            for(Building b : this.buildings){
                System.out.println((b.getType() + " for "+ b.getOwner().getName() + " est a la position " + b.getPosition().getX() + " " + b.getPosition().getY()));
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

    /*
     * give the number of ressources for a ressources
     * @return the number of ressources
     */
    public int getNumberOfRessources(Ressources r){
        if(this.resources.containsKey(r)){
            return this.resources.get(r);
        }
        return 0;
    }
}




