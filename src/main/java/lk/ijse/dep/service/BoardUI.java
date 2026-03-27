package lk.ijse.dep.service;

// Interface for handling user interface updates
public interface BoardUI {

    // Update the UI when a move is made
    void update(int col, boolean isHuman);

    // Notify the UI when there is a winner or a draw
    void notifyWinner(Winner winner);
}
