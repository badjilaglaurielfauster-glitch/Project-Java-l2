package util;




public abstract class Building {

    protected Position position;
    protected String type;
    protected int dimension;
    protected Player owner;

    /**create a building with
     * @param type the type of this building
     * @param position the position of this building
     * @param dimension the dimension of this building
     */
    public Building(String type,int dimension){
        this.type = type;
        this.position = null;
        this.dimension = dimension;
        this.owner = null;
    }



    /**return the owner of this building 
     * @return the owner of this building
     */
    public Player getOwner(){
        return this.owner;
    }
    

    /**give an owner to this building
     * @param boss the new owner of this island
     */
    public void setOwner(Player boss){
        this.owner = boss;
    }

    

    /**return the dimension of this building
     * @return the dimension of this building
     */
    public int getDimension(){
        return this.dimension;
    }


    /**return the position of thois building
     * @return the position of this building
     */
    public Position getPosition(){
        return this.position;
    }

    /**
     * sets the position of the building
     * @param position the position of the building
     */
    public void setPosition(Position position){
        this.position = position;
    }

    
    /**return the type of this building
     * @return the type of this building
     */
    public String getType(){
        return this.type;
    }



    /**
     * true if the building can evolve
     * @return true if the building can evolve else false
     */
    public abstract boolean canEvolve();


    /**
     * adds warrior to the building 
     * @param n the number of warriors you want to add
     */
    public abstract void addWarrior(int n);


    /**
     * make the building evole
     * @param playerhasRessources the number of ressources the player has
     * @return the building evolved
     * @throws CantEvolveException if the player does not have enough ressources
     */
    public abstract Building evolve(boolean playerhasRessources) throws CantEvolveException;


    /**return the coefficient de recolte pour ce batiment
     * @return the coefficient de recolte pour ce batiment
     */
    public abstract int getMultiplier();


    
}