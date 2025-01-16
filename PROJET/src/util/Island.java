package util;

public class Island {
    private Tiles tile;
    private Ressources ressource;
   // private Building buiding;


   /**create a tile
    * @param tile the type of this Island
    * @param ressource the type of ressource that this island produce
    */
    public Island(Tiles tile, Ressources ressource){
        this.tile = tile;
        this.ressource = ressource;
        //this.building = null;
    }


    
    /** create a tile sea */
    public Island(Tiles tile) {
        this.tile = tile;
    }
    


    /**return the type of this island
     * @return the type of this island
     */
    public Tiles getType(){
        return this.tile;
    }


    /**return the type of ressource produced by this island
     * @return the ressource
     */
    public Ressources getRessources(){
        return this.ressource;
    }



    /**return the building build on this island
     * @return the bulding build on this island
     */
//    public Building getBuilding(){
  //      return this.building;
    //}


    /**modify the building on this island
     * @param build the new building
     */
//    public void setBuilding(Building build){
 //       this.building = build;
  //  }


    
    /**this island produced a new ressource
     * @return a new ressource
     */
    public Potential produceRessource(){
        if(this.tile == Tiles.SEA){
            return null;
        }
        return new Potential(ressource, 0);
    }



    /**return the type of ressource associated with this tile
     * @param tipe a type of tiles
     * @return the type of ressource associated with this tile
     */
    public static  Ressources getResourceForTile(Tiles type) {
        Ressources ressource = null;
        switch (type) {
            case FOREST:
                ressource = Ressources.WOOD;  
            case MOUTAIN:
                ressource = Ressources.ORE; 
            case FIELD:
                ressource = Ressources.WHEAT;  
            case SEA:
                ressource = null;             
            case PASTURE:
                ressource = Ressources.SHEEP;             
        }
                return ressource;
    }



}
