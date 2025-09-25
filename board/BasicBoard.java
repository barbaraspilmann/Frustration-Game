package board.board;

import board.players.Player;

/**
 * Implementation of Board that represents a basic board with 18 main positions and 3 tail positions.
 * The Red Home position is 1 and the Blue Home position is 10.
 */
public class BasicBoard implements Board {
    @Override
    public int getMainPositions() {
        return 18;
    }

    @Override
    public int getTailLength() {
        return 3;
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
     * For a basic board:
     * - Red: Position 1
     * - Blue: Position 10
     * - Green: Position 5 (if 4 players)
     * - Yellow: Position 14 (if 4 players)
     */
    public int getHomePosition(String playerColor) {
        return switch (playerColor.toLowerCase()) {
            case "red" -> 1;
            case "blue" -> 10;
            case "green" -> 5;
            case "yellow" -> 14;
            default -> 1; // Default to Red's home
        };
    }
}
