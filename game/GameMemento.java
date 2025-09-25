package board.game;

import board.players.Player;
import java.util.List;
import java.util.ArrayList;

/**
 * Implements the Memento pattern to store and restore game state.
 * This allows for implementing the Undo feature.
 */
public class GameMemento {
    private final List<PlayerState> playerStates;
    private final int currentPlayerIndex;
    
    /**
     * Creates a memento that captures the current state of the game.
     * 
     * @param players The list of players in the game
     * @param currentPlayerIndex The index of the current player
     */
    public GameMemento(List<Player> players, int currentPlayerIndex) {
        this.playerStates = new ArrayList<>();
        this.currentPlayerIndex = currentPlayerIndex;
        
        // Capture the state of each player
        for (Player player : players) {
            playerStates.add(new PlayerState(
                player.getColor(),
                player.getStepIndex(),
                player.getTurns()
            ));
        }
    }
    
    /**
     * Returns the saved player states.
     */
    public List<PlayerState> getPlayerStates() {
        return playerStates;
    }
    
    /**
     * Returns the saved current player index.
     */
    public int getCurrentPlayerIndex() {
        return currentPlayerIndex;
    }
    
    /**
     * Inner class to store the state of a player.
     */
    public static class PlayerState {
        private final String color;
        private final int stepIndex;
        private final int turns;
        
        public PlayerState(String color, int stepIndex, int turns) {
            this.color = color;
            this.stepIndex = stepIndex;
            this.turns = turns;
        }
        
        public String getColor() {
            return color;
        }
        
        public int getStepIndex() {
            return stepIndex;
        }
        
        public int getTurns() {
            return turns;
        }
    }
}
