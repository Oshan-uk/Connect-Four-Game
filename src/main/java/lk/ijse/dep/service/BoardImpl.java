package lk.ijse.dep.service;

// Implementation of the Board interface
public class BoardImpl implements Board {
    private final Piece[][] pieces;   // 2D array to store the board state
    private final BoardUI boardUI;    // UI reference to update visuals

    // Getter method for accessing the entire board
    public Piece[][] getPieces() {
        return pieces;
    }

    // Fixed number of rows and columns
    public static final int NUM_OF_COLS = 6;
    public static final int NUM_OF_ROWS = 5;

    // initializes the board and UI
    public BoardImpl(BoardUI boardUI) {
        this.boardUI = boardUI;

        // Create the board -with EMPTY pieces
        this.pieces = new Piece[NUM_OF_COLS][NUM_OF_ROWS];

        // Fill all positions with EMPTY at the start
        for (int col = 0; col < NUM_OF_COLS; col++) {
            for (int row = 0; row < NUM_OF_ROWS; row++) {
                pieces[col][row] = Piece.EMPTY;
            }
        }
    }

    // Return the UI object
    @Override
    public BoardUI getBoardUI() {
        return boardUI;
    }

    // Find the first empty spot in a column
    @Override
    public int findNextAvailableSpot(int col) {
        for (int row = 0; row < NUM_OF_ROWS; row++) {
            if (pieces[col][row] == Piece.EMPTY) {   // Check for empty cell
                return row;                         // Return position of empty cell
            }
        }
        return -1;  // No space found (column is full)
    }

    // Check if a move is valid
    @Override
    public boolean isLegalMove(int col) {
        if (col < 0 || col >= NUM_OF_COLS) {  // Check column bounds
            return false;
        }
        return findNextAvailableSpot(col) != -1;  // Check if space exists
    }

    // Check if at least one legal move exists on the board
    @Override
    public boolean existLegalMoves() {
        for (int col = 0; col < NUM_OF_COLS; col++) {
            if (isLegalMove(col)) {
                return true; // If any column has space → return true
            }
        }
        return false;
    }

    // Place the player's piece on the board
    @Override
    public void updateMove(int col, Piece move) {
        int row = findNextAvailableSpot(col);  // Find available spot
        if (row != -1) {
            pieces[col][row] = move;  // Place the piece
        }
    }

    // Find if a winning condition exists
    @Override
    public Winner findWinner() {

        //Check Horizontal
        for (int row = 0; row < NUM_OF_ROWS; row++) {
            for (int col = 0; col <= NUM_OF_COLS - 4; col++) { // Only check valid columns
                Piece piece = pieces[col][row];

                // Check if there are 4 same pieces in a row
                if (piece != Piece.EMPTY &&
                        piece == pieces[col + 1][row] &&
                        piece == pieces[col + 2][row] &&
                        piece == pieces[col + 3][row]) {

                    return new Winner(piece, col, row, col + 3, row); // Return winner with positions
                }
            }
        }

        //  Check Vertical
        for (int col = 0; col < NUM_OF_COLS; col++) {
            for (int row = 0; row <= NUM_OF_ROWS - 4; row++) {
                Piece piece = pieces[col][row];

                // Check if there are 4 same pieces in a column
                if (piece != Piece.EMPTY &&
                        piece == pieces[col][row + 1] &&
                        piece == pieces[col][row + 2] &&
                        piece == pieces[col][row + 3]) {

                    return new Winner(piece, col, row, col, row + 3); // Return winner with positions
                }
            }
        }

        // No winner found return EMPTY
        return new Winner(Piece.EMPTY);
    }
}
