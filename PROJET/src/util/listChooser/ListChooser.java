package util.listChooser;

import java.util.*;

public interface ListChooser {


    /**Display a list of choices and return the selected element
     * @param <T> Type of elements
     * @param message a message displayed to thr user
     * @param options the list of options to choose
     * @return the selected element
     */
    <T> T choose(String message, List<T> options);

    

    
}
