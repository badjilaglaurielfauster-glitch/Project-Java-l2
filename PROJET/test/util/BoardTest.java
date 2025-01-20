package util;

public class BoardTest {
    


    public void isProximityRuleValid(){
        Board board = new Board(7, 7);
        assertTrue(board.validateProximityRule());
        Board board2 = new Board(7, 7);
        Board board3 = new Board(7, 7);
        Board board4 = new Board(7, 7);
        Board board5 = new Board(7, 7);
        Board board6 = new Board(7, 7);
        assertTrue(board2.validateProximityRule());
        assertTrue(board3.validateProximityRule());
        assertTrue(board4.validateProximityRule());
        assertTrue(board5.validateProximityRule());
        assertTrue(board6.validateProximityRule());

        
    }
    public void isProximityRuleValid(){
        Board board = new Board(7, 7);
        assertTrue(board.validateBoard());
        Board board2 = new Board(7, 7);
        Board board3 = new Board(7, 7);
        Board board4 = new Board(7, 7);
        Board board5 = new Board(7, 7);
        Board board6 = new Board(7, 7);
        assertTrue(board2.validateBoard());
        assertTrue(board3.validateBoard());
        assertTrue(board4.validateBoard());
        assertTrue(board5.validateBoard());
        assertTrue(board6.validateBoard());

        
    }
}
