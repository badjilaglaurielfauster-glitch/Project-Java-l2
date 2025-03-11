package demeter.buildingDemeter;
import util.Building;
import util.CantEvolveException;

public class Farm extends Building {

    
    public Farm(int dimension){
        super("Farm", dimension);
    }

    @Override
     /**
      * true if this building can evolve
      * @return boolean
      */
    public boolean canEvolve() {
        return true;
    }

    @Override
    /**return a new building evolved
     * @return the evolution of thi building
     * @throws CantEvolveException
     */
    public Building evolve(Boolean canEvolve) throws CantEvolveException {
        if(this.canEvolve() || canEvolve){
            return new Exploitation(this.getDimension());
        }
        throw new CantEvolveException("This Building can't evolve");
    }

    @Override
    /**return the coefficient multiplicateur du Building
     * @return the coefficient multiplicateur du Building
     */
    public int getMultiplier() {
       return 1;
    }

    @Override
    public void addWarrior(int n) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addWarrior'");
    }

    
    
}
