package lk.ijse.dep.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AiPlayer extends Player {

    private static final Random RANDOM = new Random();  // Random move generator

    public AiPlayer(Board board) {
        super(board);
    }

    @Override
    public void movePiece(int col) {

        if (!board.existLegalMoves()) return;  // No legal moves left

        int selectedCol = findSmartMove();  // Get best move

        board.updateMove(selectedCol, Piece.GREEN);
        board.getBoardUI().update(selectedCol, false);

        Winner winner = board.findWinner();  // Check for winner
        if (winner.getWinningPiece() != Piece.EMPTY) {
            board.getBoardUI().notifyWinner(winner);  // Notify win
        } else if (!board.existLegalMoves()) {
            board.getBoardUI().notifyWinner(new Winner(Piece.EMPTY));  // Notify draw
        }
    }

    private int findSmartMove() {

        // Try to win the game
        for (int c = 0; c < BoardImpl.NUM_OF_COLS; c++) {
            if (board.isLegalMove(c)) {
                int r = ((BoardImpl) board).findNextAvailableSpot(c);
                ((BoardImpl) board).getPieces()[c][r] = Piece.GREEN;

                if (board.findWinner().getWinningPiece() == Piece.GREEN) {
                    ((BoardImpl) board).getPieces()[c][r] = Piece.EMPTY;
                    return c;
                }

                ((BoardImpl) board).getPieces()[c][r] = Piece.EMPTY;
            }
        }

        // Try to block opponent
        for (int c = 0; c < BoardImpl.NUM_OF_COLS; c++) {
            if (board.isLegalMove(c)) {
                int r = ((BoardImpl) board).findNextAvailableSpot(c);
                ((BoardImpl) board).getPieces()[c][r] = Piece.BLUE;

                if (board.findWinner().getWinningPiece() == Piece.BLUE) {
                    ((BoardImpl) board).getPieces()[c][r] = Piece.EMPTY;
                    return c;
                }

                ((BoardImpl) board).getPieces()[c][r] = Piece.EMPTY;
            }
        }

        // If no win/block, choose random legal move
        List<Integer> legalMoves = new ArrayList<>();
        for (int c = 0; c < BoardImpl.NUM_OF_COLS; c++) {
            if (board.isLegalMove(c)) legalMoves.add(c);
        }

        return legalMoves.get(RANDOM.nextInt(legalMoves.size()));  // Select random move
    }
}
