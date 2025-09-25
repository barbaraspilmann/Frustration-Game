package board.board;

import board.players.Player;

/**
 * Implementation of Board that represents a large board with 36 main positions and 6 tail positions.
 * The Red Home position is 1 and the Blue Home position is 19.
 */
public class LargeBoard implements Board {
    @Override
    public int getMainPositions() {
        return 36;
    }

    @Override
    public int getTailLength() {
        return 6;
    }

    @Override
    public int calculatePosition(int current, int roll, Player player) {
        if (current == -1) { // Starting from home
            return player.getPositionFromStep(roll - 1);
        }
        
        int newStep = player.getStepIndex() + roll;
        int maxStep = player.getMaxStepIndex();
        
        if (newStep > maxStep) {
            return player.getPositionFromStep(maxStep);
        }
        
        return player.getPositionFromStep(newStep);
    }
    
    /**
     * Returns the home position for a player based on their color.
     * For a large board:
     * - Red: Position 1
     * - Blue: Position 19
     * - Green: Position 10 (if 4 players)
     * - Yellow: Position 28 (if 4 players)
     */
    public int getHomePosition(String playerColor) {
        return switch (playerColor.toLowerCase()) {
            case "red" -> 1;
            case "blue" -> 19;
            case "green" -> 10;
            case "yellow" -> 28;
            default -> 1; // Default to Red's home
        };
    }
}
