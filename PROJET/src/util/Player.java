package util;
import ares.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class Player {
    private String name;
    private List<BuildingAres> buildings;
    private Map<Ressources, Integer> resources;
    private List<Action> actions;

public Player(String name) {
        this.name = name;
        this.buildings = new ArrayList<>();
        this.resources = new HashMap<>();
        this.actions = new ArrayList<>();
    }  

public String getName() {
        return name;
    }

public void addRessource(Ressources res, int quantity) {
        int currentQuantity = 0;
        if (resources.containsKey(res)) {
            currentQuantity = resources.get(res);
        }
        resources.put(res, currentQuantity + quantity);
    }   
public int recolte(Ressources res) {
        if (resources.containsKey(res)) {
            return resources.get(res);
        }
        return 0;
    }

public void removeResource(Ressources res, int quantity) {
        if (resources.containsKey(res)) {
            int currentQuantity = resources.get(res);
            resources.put(res, currentQuantity - quantity);
            if (resources.get(res) <= 0) {
                resources.remove(res);
            }
        }
}


public void addBuilding(BuildingAres bat) {
        buildings.add(bat);
    }

public void removeBuilding(BuildingAres bat) {
        buildings.remove(bat);
    }

public void addAction(Action action) {
        actions.add(action);
    }


public abstract void act(Action action);
}




