package lk.ijse.dep.service;


public abstract class Player {

    protected Board board;  // Reference to the game board


    public Player(Board board) {
        this.board = board;
    }


    public abstract void movePiece(int col);  // Player's move (column number)
}
