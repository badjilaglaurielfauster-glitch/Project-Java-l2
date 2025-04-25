package util.listChooser;

import java.util.*;

public class ConsoleListChooser implements ListChooser {
    private final Scanner scanner = new Scanner(System.in);

    @Override
    public <T> T choose(String message, List<T> options) {

        if(options.isEmpty()){
            throw new IllegalArgumentException("Aucune options disponible");
        }
        
        int choice = -1;
        while(choice < 1 || choice > options.size()){
            System.out.println("Entrez le numero de votre choix : ");
            try{
                choice = Integer.parseInt(scanner.nextLine().trim());
            }
            catch(NumberFormatException e){
                System.out.println("Entrée invalide. Veuillez entrer un nombre.");
            }
    }
        return options.get(choice-1);
    }

        
    }
    

