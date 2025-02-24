package util;

import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;




public class BoardTest {
    

    @Test
    public void isProximityRuleValid(){
        Board board = new Board(10, 10);
        assertTrue(board.validateProximityRule());
        Board board2 = new Board(10, 10);
        Board board3 = new Board(10, 10);
        Board board4 = new Board(10, 10);
        Board board5 = new Board(10, 10);
        Board board6 = new Board(10, 10);
        assertTrue(board2.validateProximityRule());
        assertTrue(board3.validateProximityRule());
        assertTrue(board4.validateProximityRule());
        assertTrue(board5.validateProximityRule());
        assertTrue(board6.validateProximityRule());

        
    }


    @Test
    public void VisProximityRuleValid(){
        Board board = new Board(10, 10);
        board.trucBoard();
        assertTrue(board.validateBoard());
        Board board2 = new Board(10, 10);
        Board board3 = new Board(10, 10);
        Board board4 = new Board(10, 10);
        Board board5 = new Board(10, 10);
        Board board6 = new Board(10, 10);
        board2.trucBoard();
        board3.trucBoard();
        board4.trucBoard();
        board5.trucBoard();
        board6.trucBoard();

        assertTrue(board2.validateBoard());
        assertTrue(board3.validateBoard());
        assertTrue(board4.validateBoard());
        assertTrue(board5.validateBoard());
        assertTrue(board6.validateBoard());

        
    }
}
