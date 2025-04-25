package util;

public class Island {
    private Tiles tile;
    private Building building;
    private Position position;


   /**create a tile
    * @param tile the type of this Island
    * @param position the position of the island
    */
    public Island(Tiles tile,Position position){
        this.tile = tile;
        this.position = position;
        this.building = null;
    }


    /**
     * provide the position of the island
     * @return the position on the board of the island
     */
    public Position getPosition(){
        return this.position;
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
    public Building getBuilding(){
        return this.building;
    }


    /**modify the building on this island
     * @param build the new building
     */
    public void setBuilding(Building build){
       this.building = build;
   }


    
    /**this island produced a new ressource
     * @return a new ressource
     */
    public Yield produceRessource(){
        int coeff = (this.building != null)? this.building.getMultiplier() : 1;
        Yield yield = this.tile.produceRessources();

        if (yield == null) {  
        System.out.println("Erreur: produceRessources() a retourné null pour la tuile " + this.getType());
        return null; 
    }
        return new Yield(yield.getRessources(), yield.getQuantity()*coeff);

    }



}
