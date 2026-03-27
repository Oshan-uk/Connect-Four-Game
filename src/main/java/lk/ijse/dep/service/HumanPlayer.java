package lk.ijse.dep.service;

// represents a real player
public class HumanPlayer extends Player {

    // Constructor calls the parent (Player) constructor
    public HumanPlayer(Board board) {
        super(board);
    }

    // Method that handles player's move
    @Override
    public void movePiece(int col) {

        // Check if selected column is full or not full
        if (board.isLegalMove(col)) {

            // Place the BLUE piece in the selected column
            board.updateMove(col, Piece.BLUE);

            // Update the UI with the move
            board.getBoardUI().update(col, true);

            // Check if there is a winner after this move
            Winner winner = board.findWinner();
            if (winner.getWinningPiece() != Piece.EMPTY) {

                // Notify the UI if someone wins
                board.getBoardUI().notifyWinner(winner);

            } else if (!board.existLegalMoves()) {
                // If no more legal moves and no winner  shows Match Draw
                board.getBoardUI().notifyWinner(new Winner(Piece.EMPTY));
            }
        }
    }
}
