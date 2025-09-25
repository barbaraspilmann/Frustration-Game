package board.board;

import board.players.Player;

/**
 * Interface for board implementations in the Frustration game.
 * Defines methods for getting board dimensions and calculating positions.
 */
public interface Board {
    /**
     * Returns the number of positions on the main board.
     */
    int getMainPositions();
    
    /**
     * Returns the number of positions in the tail.
     */
    int getTailLength();
    
    /**
     * Calculates the new position based on current position and roll.
     */
    int calculatePosition(int current, int roll, Player player);
    
    /**
     * Returns the home position for a player based on their color.
     */
    int getHomePosition(String playerColor);
}