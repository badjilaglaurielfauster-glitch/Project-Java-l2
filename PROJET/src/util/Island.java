package util;

import java.util.List;

public class Island {
    private Tiles tile;
    private List<Building> buildings;


   /**create a tile
    * @param tile the type of this Island
    */
    public Island(Tiles tile){
        this.tile = tile;
       
        this.buildings = null;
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
    public List<Building> getBuilding(){
        return this.buildings;
    }


    /**modify the building on this island
     * @param build the new building
     */
    public void addBuilding(Building build){
      if(!this.buildings.contains(build)) {
    	  this.buildings.add(build);
      }
   }


    
    /**this island produced a new ressource
     * @return a new ressource
     */
    public Yield produceRessource(){
    	int coeff = 1;
    	
    	if(!this.buildings.isEmpty() && this.buildings != null) {
    		for(Building b : this.buildings) {
    			coeff *= b.getMultiplier();    		}
    	}
    	
    
    
    Yield res = this.tile.produceRessources();
    
    if(res == null) {
    	System.out.println("Erreur truc null");
    }
    
    return new Yield(res.getRessources(), res.getQuantity() * coeff);

}
}