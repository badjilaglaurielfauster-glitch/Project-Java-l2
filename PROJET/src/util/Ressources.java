package util;

public enum Ressources {

    WOOD("WOOD"),
    SHEEP("SHEEP"), 
    ORE("ORE"), 
    WHEAT("WHEAT");
    
    private String ressources;

    /**
    *Ressources constructor with the ressource.
    * @param ressources the ressources.
    */
    Ressources(String ressources){
        this.ressources = ressources; 
    }
        
    /**
    * Get the ressources of the constructor.
    * @return ressources of the constuctor.
    */
    public String getRessources(){
       return this.ressources ;
    } 

}
