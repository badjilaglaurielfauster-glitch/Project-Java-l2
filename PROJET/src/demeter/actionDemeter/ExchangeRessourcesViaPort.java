package demeter.actionDemeter;
import util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import demeter.PlayerDemeter;
import util.listChooser.ListChooser;

public class ExchangeRessourcesViaPort implements Action{

    private GameManager gManager;
    public ExchangeRessourcesViaPort(GameManager gManager) {
        this.gManager = gManager;
    }

    /**return the list of all the ressources
     * @return the list of all the ressources
     */
    public List<Ressources> getRessources(){
        List<Ressources> ressources = new ArrayList<>();
        for(Ressources r : Ressources.values()){
            ressources.add(r);
        }
        return ressources;
       
    }

    /**Make the exchange of ressources
     * @param given the ressources we give
     * @param wanted the ressources we want
     * @throws CantMakeThisActionException if the player doesn't have enough ressources
     */
    public void makeExchange(Ressources given, Ressources wanted) throws CantMakeThisActionException{
        PlayerDemeter player = (PlayerDemeter)this.gManager.getCurrentPlayer();

        Map<Ressources, Integer> cost = new HashMap<>();
        cost.put(given, 2);

        if(!player.hasEnoughMoney(cost)){
            throw new CantMakeThisActionException("Pas assez de ressources nécessaires pour l'échange.");
        }
        player.removeResource(given, 2);
        player.addRessource(wanted, 1);
       

    }



    /**return true if the player has a port
     * @return true if the player has a port
     */
    public boolean hasPort(){
        for(Building b : this.gManager.getCurrentPlayer().getBuildings()){
            if(b instanceof Port){
                return true;
            }
        }
        return false;
    }

    /**return the ressources wanted by the player
     * @param list the listchooser
     * @return the ressources wanted by the player
     */
    public Ressources choosewantedRessources(ListChooser list){
        int i = 1;
        System.out.println("Ressources disponibles :");
        for(Ressources r : Ressources.values()){
            System.out.println(i + ". "+r);
            i++;
        }
        return list.choose("Quelle ressource voulez-vous obtenir ?", this.getRessources());
    }


    /**return the ressources we give
     * @param list the listchooser
     * @return the ressources we give
     */
    public Ressources chooseGivenRessources(ListChooser list){
        Map<Ressources, Integer> resources = this.gManager.getCurrentPlayer().getResources();
        List<Ressources> availableResources = new ArrayList<>(resources.keySet());

        
        
        System.out.println("Ressources du joueur " + this.gManager.getCurrentPlayer().getName() + " : ");
        for (int j = 0; j < availableResources.size(); j++) {
            Ressources resource = availableResources.get(j);
            System.out.println((j + 1) + ". " + resource + " : " + resources.get(resource));
        }
        return list.choose("Quelle ressource voulez-vous donner ?", availableResources);
    }



    /*
     * make the player exchange ressources if he has port else throw CantMakeThisActionException
     * if the player tries to exchange more than he has throw CantMakeThisActionException
     * 
     */
    public void act() throws CantMakeThisActionException{
        

        if(!this.hasPort()){
            throw new CantMakeThisActionException("Vous n'avez pas de port.");
        }
        ListChooser list = this.gManager.getConsoleChoose();
        Ressources wanted = this.choosewantedRessources(list);
        Ressources given = this.chooseGivenRessources(list);
        this.makeExchange(given, wanted);
        System.out.println("Échange effectué : 2 " + given + " contre 1 " + wanted + ".");
        
    }


    /**
     *  provide the name of the action 
     * 
     * */
    public String getActionName(){
        return "Echange 3 ressources identiques contre 3 autres";
    }
    
}
