package util;

public enum Direction {

        E(1, 0),    // East (right)
        N(0, -1),   // North (up)
        W(-1, 0),   // West (left)
        S(0, 1),    // South (down)
        NW(-1, -1), // Northwest (up-left)
        NE(1, -1),  // Northeast (up-right)
        SW(-1, 1),  // Southwest (down-left)
        SE(1, 1);   // Southeast (down-right)
        
    
        private  int dx ;
        private int dy ;
    
        /**
         * Direction constrcutor with changes in x and y  
         * @param dx the change in the x coordinate.
         * @param dy the change in the y coordinate.
         */
        Direction(int dx, int dy){
            this.dx = dx;
            this.dy = dy; 
        }
        
        /**
         * Gets the change in the x coordinate for this direction .
         * @return the change in the x coordinate dx.
         */
        public int getDirX(){
            return this.dx ;
        } 
    
        /**
         * Gets the change in the y coordinate for this direction .
         * @return the change in the y coordinate dy 
         */
        public int getDirY(){
            return this.dy ;
        }
    
    
    }
