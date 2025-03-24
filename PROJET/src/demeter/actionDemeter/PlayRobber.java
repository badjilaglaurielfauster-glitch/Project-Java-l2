package demeter.actionDemeter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

import demeter.PlayerDemeter;
import util.Action;
import util.CantMakeThisActionException;
import util.GameManager;
import util.Ressources;

public class PlayRobber implements Action {

    private GameManager gamemanager;
    
    /*
     * Constructor of the class 
     */
    public PlayRobber (GameManager g){
        this.gamemanager = g ;
    }
    

    @Override
    /**
     * Method to Return the name of the action with his price
     * @return a string with the name and the price of the action    private GameManager gamemanager;

     */
    public String getActionName() {
        return "Utiliser un voleur";
    }

    @Override
    /**
     * method to verify if the action is possible to do and do the action if it's possible
     */
    public void act() throws CantMakeThisActionException {

        System.out.println("quelle ressource voulez vous obtenir ? ecrivez 1:pour minerais , 2 pour blé , 3 pour mouton , 4 pour bois");
        @SuppressWarnings("resource")
        Scanner scanner = new Scanner(System.in);
        int value = scanner.nextInt() -1;
        HashMap<Ressources,Integer> ressource = new HashMap<>();
        ArrayList<Ressources> ressourcesOfGame = new ArrayList<>();
        ressourcesOfGame.add(Ressources.ORE);
        ressourcesOfGame.add(Ressources.WHEAT);
        ressourcesOfGame.add(Ressources.SHEEP);
        ressourcesOfGame.add(Ressources.WOOD);

        PlayerDemeter p1 =  (PlayerDemeter)this.gamemanager.getCurrentPlayer();
        PlayerDemeter p2 =  (PlayerDemeter)this.gamemanager.getOtherPlayer();

        if (p1.getNbRobber()>=1){
            if(0 <= value && value < 4){
                Map<Ressources,Integer> cost = new HashMap<>();
                int valeur = p2.getNumberOfRessources(ressourcesOfGame.get(value));
                cost.put(ressourcesOfGame.get(value),valeur);
                p2.spendRessources(cost);
                p1.addRessource(ressourcesOfGame.get(value), valeur);
            }
        
            else{
                throw new CantMakeThisActionException("le nombre choisi ne correspond pas a une ressoure");
            }
        }
        else {
            throw new CantMakeThisActionException("Vous n'avez pas encore acheté de voleur");
        }

    }
}