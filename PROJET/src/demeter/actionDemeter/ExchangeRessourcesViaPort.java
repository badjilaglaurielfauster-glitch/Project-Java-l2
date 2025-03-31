package demeter.actionDemeter;
import util.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import util.listChooser.ListChooser;

public class ExchangeRessourcesViaPort implements Action{

    private GameManager gManager;
    public ExchangeRessourcesViaPort(GameManager gManager) {
        this.gManager = gManager;
    }
    /*
     * make the player exchange ressources if he has port else throw CantMakeThisActionException
     * if the player tries to exchange more than he has throw CantMakeThisActionException
     * 
     */
    public void act() throws CantMakeThisActionException{
        boolean hasPort = false;
        for (Building b : this.gManager.getCurrentPlayer().getBuildings()){
            if(b instanceof Port) {
                hasPort = true;
                break;
            }
        }
        if (!hasPort){
            throw new CantMakeThisActionException("you don't have a Port");
        }

        ListChooser list = this.gManager.getConsoleChoose();
        List<Ressources> ressources = new ArrayList<>();
        ressources.add(Ressources.ORE);
        ressources.add(Ressources.SHEEP);
        ressources.add(Ressources.WHEAT);
        ressources.add(Ressources.WOOD);

        System.out.println("Quelle ressource voulez-vous obtenir ?");
        for (int i = 0; i < ressources.size(); i++) {
            System.out.println((i + 1) + ". " + ressources.get(i).toString());
        }
        Ressources ressourceToObtainName = list.choose("Entrez le numéro de votre choix :", ressources);

        // Afficher les options pour la ressource à échanger
        System.out.println("Contre quelle ressource voulez-vous l'échanger ?");
        for (int i = 0; i < ressources.size(); i++) {
            System.out.println((i + 1) + ". " + ressources.get(i).toString());
        }
        Ressources ressourceToExchangeName = list.choose("Entrez le numéro de votre choix :", ressources);




        Map<Ressources,Integer>cost = new HashMap<>();

        if (this.gManager.getCurrentPlayer().hasEnoughMoney(cost)) {
            this.gManager.getCurrentPlayer().removeResource(ressourceToExchangeName, 2);
            this.gManager.getCurrentPlayer().addRessource(ressourceToObtainName, 1);
            System.out.println("Échange effectué : 2 " + ressourceToExchangeName + " contre 1 " + ressourceToObtainName + ".");
        } else {
            throw new CantMakeThisActionException("Pas assez de ressources nécessaires pour l'échange.");
        }



        
    }


    /**
     *  provide the name of the action 
     * 
     * */
    public String getActionName(){
        return "Echange 3 ressources identiques contre 3 autres";
    }
    
}
