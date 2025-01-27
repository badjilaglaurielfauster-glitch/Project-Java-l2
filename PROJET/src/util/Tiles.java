package util;



public abstract class Tiles {
    
    protected Ressources ressources;


    public Tiles(Ressources ressources){
        this.ressources = ressources;
    }


    /**return the type of ressource for this Tiles
     * @return the type of ressource for this Tils
     */
    public Ressources getRessources(){
        return this.ressources;
    }

    /**return a new Ressource produced by the Tile
     * @return a new Ressource produced by the Tile
     */
    public abstract Yield produceRessources();

}