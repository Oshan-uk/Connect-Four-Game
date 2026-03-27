package lk.ijse.dep.service;

// defines all required methods for the game board
public interface Board {


    // Return UI object to update screen
    BoardUI getBoardUI();

    // Find next empty row in a given column
    int findNextAvailableSpot(int col);

    // Check if a move, column is not full & inside range
    boolean isLegalMove(int col);

    // Check if at least one valid move exists on board
    boolean existLegalMoves();

    // Place the piece on the board
    void updateMove(int col, Piece move);

    // Check if there is a winner
    Winner findWinner();
}
