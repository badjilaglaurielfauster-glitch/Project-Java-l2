package util;

import java.util.*;

import util.listChooser.*;

public class Exchange3Ressources implements Action{
    private GameManager gManager;



    public Exchange3Ressources(GameManager gManager){
        this.gManager = gManager;
    }

    /**list of ressources
     * @return the list of ressources
     */
    public List<Ressources> getRessources(){
        List<Ressources> list = new ArrayList<Ressources>();
        for(Ressources r : Ressources.values()){
            list.add(r);
        }
        return list;

    }





    /**return the ressources wanted by the player
     * @param list the listchooser
     * @return the ressources wanted by the player
     */
    public Ressources chooseWantedRessources(ListChooser list){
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
    public Ressources chooseGiveRessources(ListChooser list){
        Map<Ressources, Integer> resources = this.gManager.getCurrentPlayer().getResources();

        int i = 0;
        
        System.out.println("Ressources du joueur " + this.gManager.getCurrentPlayer().name + " : ");
        for (Map.Entry<Ressources, Integer> entry : resources.entrySet()) {
            System.out.println((i+1)+". " + entry.getKey() + " : " + entry.getValue());
            i++;
        }
        return list.choose("Quelle ressource voulez-vous donner ?", new ArrayList<>(resources.keySet()));
    }






    /**
     * Makes the current player exchange ressources
     * 
     */
    public void act()throws CantMakeThisActionException{
        ListChooser list = this.gManager.getConsoleChoose();
        Ressources wantedRessource = this.chooseWantedRessources(list);
        Ressources giveRessource = this.chooseGiveRessources(list);

        Map<Ressources,Integer> cost = new HashMap<>();
        cost.put(giveRessource, 3);
        Player player = gManager.getCurrentPlayer();

        if(! player.hasEnoughMoney(cost)){
            throw new CantMakeThisActionException("Vous n'avez pas assez de ressources");
        }
        player.spendRessources(cost);
        player.addRessource(wantedRessource, 1);
        System.out.println("Echange effectué avec succes : 3 "+giveRessource+" contre 1 "+wantedRessource );


        

    }
    /**
     *  provide the name of the action 
     * 
     * */
    public String getActionName(){
        return "Echange 3 ressources identiques contre 3 autres";
    }
}