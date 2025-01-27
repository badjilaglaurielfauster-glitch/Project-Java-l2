package util;

public class Yield {
    private Ressources type;
    private int quantity;


    /**create a ressource
     * @param type the type of this ressource
     * @param quantity his quantity
     */
    public Yield(Ressources type, int quantity){
        this.quantity = quantity;
        this.type = type;
    }

    
    /**return the quantity of this ressource
     * @return the quantity of this ressource
     */
    public int getQuantity(){
        return this.quantity;
    }



    /**return the type of this ressource
     * @return the type of this ressource
     */
    public Ressources getRessources(){
        return this.type;
    }


    /**add a number at the quantity of this ressource 
     * @param x add the x of the quantity
     */
    public void addQuantity(int x){
        this.quantity += x;
    }


    /**remove a number in the quantity of this ressource
     * @param x subb the x of the quantity
     */
    public void subQuantity(int x){
        this.quantity -= x; 
    }


    
}
