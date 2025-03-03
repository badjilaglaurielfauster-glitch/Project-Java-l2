import util.*;

import java.util.Scanner;


public class exchangeRessources implements Actions{

    public void act(Player player){
        System.out.println("quelle ressource voulez vous echanger? ecrivez 1:pour minerais , 2 pour blé , 3 pour mouton , bois");
        Scanner scanner = new Scanner(System.in);
        int value = scanner.nextInt();

    }

    public String getActionName(){
        return "exchangeRessources";
    }
}