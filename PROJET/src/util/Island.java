package util;

public class Island {
    private Tiles tile;
   // private Building buiding;


   /**create a tile
    * @param tile the type of this Island
    * @param  the type of ressource that this island produce
    */
    public Island(Tiles tile){
        this.tile = tile;
       
        //this.building = null;
    }


   

    /**return the type of this island
     * @return the type of this island
     */
    public String getType(){
        return this.tile.getClass().getSimpleName();
    }


    /**return the type of ressource produced by this island
     * @return the ressource
     */
    public Ressources getRessources(){
        return this.tile.getRessources();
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
        return this.tile.produceRessources();
    }



}