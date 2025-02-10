package util;

import java.util.List;

public class GameManager {

    protected Player player1;
    protected Player player2;
    protected Board Board;


    public GameManager(Player player1,Player player2){
        this.player1 = player1;
        this.player2 = player2;
        this.Board = new Board(10, 10);
    }


    public Board getBoard(){
        return this.Board;
    }



    


}
