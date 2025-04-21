package demeter.actionDemeter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import demeter.PlayerDemeter;
import util.Action;
import util.CantMakeThisActionException;
import util.GameManager;
import util.Ressources;
import util.listChooser.ListChooser;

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

        ListChooser list = this.gamemanager.getConsoleChoose();

        List<Ressources> ressource = new ArrayList<>();
        ressource.add(Ressources.ORE);
        ressource.add(Ressources.SHEEP);
        ressource.add(Ressources.WHEAT);
        ressource.add(Ressources.WOOD);

        PlayerDemeter p1 = (PlayerDemeter) this.gamemanager.getCurrentPlayer();
        PlayerDemeter p2 = (PlayerDemeter) this.gamemanager.choosePlayer(list);


        if(p1.getNbRobber() >= 1){



            System.out.println("Quelle ressource voulez vous obtenir ?");
            for (int i = 0; i < ressource.size(); i++) {
                System.out.println((i + 1) + ". " + ressource.get(i));
            }

            Ressources selectedRessources = list.choose("Entrez le numéro de votre choix :", ressource);

            

            

            Ressources steal = null;
            switch (selectedRessources) {
                case WOOD :
                    steal = Ressources.WOOD;
                    break;

                case ORE :
                    steal = Ressources.ORE;
                    break;

                case WHEAT :
                    steal = Ressources.WHEAT;
                    break;
                
                case SHEEP :
                    steal = Ressources.SHEEP;
                    break;
        
            }

            if (steal != null) {
                Map<Ressources, Integer> cost = new HashMap<>();
                int valeur = p2.getNumberOfRessources(steal);
                cost.put(steal, valeur);
                p2.spendRessources(cost);
                p1.addRessource(steal, valeur);
                System.out.println("Vous avez volé "+ valeur + " "+steal+ "au joueur " +p2.getName());
            } else {
                throw new CantMakeThisActionException("La ressource choisie n'est pas valide.");
            }
        } else {
            throw new CantMakeThisActionException("Vous n'avez pas encore acheté de voleur.");
        }
    }





        }







        

    
