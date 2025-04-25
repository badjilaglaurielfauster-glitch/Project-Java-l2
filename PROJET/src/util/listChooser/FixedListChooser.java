package util.listChooser;

import java.util.List;
import java.util.LinkedList;
import java.util.Queue;

public class FixedListChooser implements ListChooser {
    
    private Queue<Integer> fixQueue = new LinkedList<>();


    /**Define a fixed sequences of choices that will be returned by successive calls to choose()
     * the choices will be add at the end of queue and will be removed from the front of the queue
     * @param values an array of integers that will be used to fill the queue
     */
    public void setFixedValues(int ... values){
        for(int value : values){
            fixQueue.offer(value);

        }
    }


    /**Return the next value in the queue and remove it from the queue
     * @return the next value in the queue
     */
    @Override
    public<T> T choose(String message, List<T> options){

        if(options == null || options.isEmpty()){
            throw new IllegalArgumentException("The list of options is empty or null.");
        }

        if(! fixQueue.isEmpty()){
            int index = fixQueue.poll();

            if(index >=0 && index < options.size()){
                return options.get(index);
        }else{
            throw new IndexOutOfBoundsException("The index is out of bounds.");
        }

    }
    else{
        throw new IllegalStateException("The queue is empty. No more choices available.");
    }
    }


    
    
}
