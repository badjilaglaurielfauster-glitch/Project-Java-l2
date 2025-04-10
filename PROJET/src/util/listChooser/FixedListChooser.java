package util.listChooser;

import java.util.List;

public class FixedListChooser implements ListChooser {
    private  int index = 1;

   

    



    @Override
    public <T> T choose(String message, List<T> options) {
        if(options ==  null || options.isEmpty()){
            throw new IllegalArgumentException("The list is empty or null");
        }

        T choice = options.get(index);
        index = (index + 1) % options.size();
        
        return choice;
    }
    
}
