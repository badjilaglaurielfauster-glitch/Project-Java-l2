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



    /**return true if this building can evolve */
    public abstract boolean canEvolve();


    /**add a the warrior to this building */
    public abstract void addWarrior(int n);


    /**this building evolve in other type */
    public abstract Building evolve(Boolean playerhasRessources) throws CantEvolveException;


    /**return the coefficient de recolte pour ce batiment
     * @return the coefficient de recolte pour ce batiment
     */
    public abstract int getMultiplier();


    
}