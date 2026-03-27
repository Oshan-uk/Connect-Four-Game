package lk.ijse.dep.service;

public class Winner {

    private Piece winningPiece;  // Stores which piece won
    private int col1;            // Starting column of winning line
    private int row1;            // Starting row of winning line
    private int col2;            // Ending column of winning line
    private int row2;            // Ending row of winning line

    // Constructor with winning piece + all coordinates
    public Winner(Piece winningPiece, int col1, int row1, int col2, int row2) {
        this.winningPiece = winningPiece;
        this.col1 = col1;
        this.row1 = row1;
        this.col2 = col2;
        this.row2 = row2;
    }

    // Constructor when only winning piece is known (no coordinates)
    public Winner(Piece winningPiece) {
        this.winningPiece = winningPiece;
        this.col1 = -1; // -1 means no position
        this.col2 = -1;
        this.row1 = -1;
        this.row2 = -1;
    }

    // Setter for winningPiece
    public void setWinningPiece(Piece winningPiece) {
        this.winningPiece = winningPiece;
    }

    // Getter for winningPiece
    public Piece getWinningPiece() {
        return winningPiece;
    }

    // Setter for col1
    public void setCol1(int col1) {
        this.col1 = col1;
    }

    // Getter for col1
    public int getCol1() {
        return col1;
    }

    // Setter for row1
    public void setRow1(int row1) {
        this.row1 = row1;
    }

    // Getter for row1
    public int getRow1() {
        return row1;
    }

    // Setter for col2
    public void setCol2(int col2) {
        this.col2 = col2;
    }

    // Getter for col2
    public int getCol2() {
        return col2;
    }

    // Setter for row2
    public void setRow2(int row2) {
        this.row2 = row2;
    }

    // Getter for row2
    public int getRow2() {
        return row2;
    }

    // Returns object data as text (for debugging/printing)
    @Override
    public String toString() {
        return "Winner{" +
                "winningPiece=" + winningPiece +
                ", col1=" + col1 +
                ", row1=" + row1 +
                ", col2=" + col2 +
                ", row2=" + row2 +
                '}';
    }
}
