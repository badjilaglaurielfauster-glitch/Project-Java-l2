package util;

public class Position {
    private int x;
    private int y;

    /**create a position
     * @param x the coordinate x
     * @param y the coordinate y
     */
    public Position(int x, int y){
        this.x = x;
        this.y = y;
    }


    /**return the coordinate x
     * @return the coordinate x
     */
    public int getX(){
        return this.x;
    }


    /**return the coordinate y
     * @return the coordinate y
     */
    public int getY(){
        return this.y;
    }


    /**return true if two positions are equals
     * @param obs the Object position to compare
     * @return true if two positions are equals
     */
    public boolean equals(Object obs){
        if (!( obs instanceof Position)){
            return false;
        }
        Position pos = (Position ) obs;
        return this.x == pos.getX() && this.y == pos.getY();
    }
    
}
