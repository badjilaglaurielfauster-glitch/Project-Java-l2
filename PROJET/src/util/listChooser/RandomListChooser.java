package util.listChooser;

import java.util.List;
import java.util.Random;

public class RandomListChooser implements ListChooser {
    private final Random alea = new Random();

    @Override
    public <T> T choose(String message, List<T> options) {

        if(options.isEmpty()){
            throw new IllegalArgumentException("Aucune options possibles");
        }
        int choice = alea.nextInt(options.size());
        return options.get(choice);

    }
    
}
