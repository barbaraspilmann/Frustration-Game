package board.game;

/**
 * Configuration class for the Frustration game.
 * Uses the Builder pattern to create configurations with different variations.
 */
public class GameConfig {
    private final boolean exactEnd;
    private final boolean sendHomeOnHit;
    private final boolean singleDie;
    private final boolean largeBoard;
    private final boolean fourPlayers;
    private final boolean undoEnabled;

    // Private constructor
    private GameConfig(boolean exactEnd, boolean sendHomeOnHit, boolean singleDie, 
                      boolean largeBoard, boolean fourPlayers, boolean undoEnabled) {
        this.exactEnd = exactEnd;
        this.sendHomeOnHit = sendHomeOnHit;
        this.singleDie = singleDie;
        this.largeBoard = largeBoard;
        this.fourPlayers = fourPlayers;
        this.undoEnabled = undoEnabled;
    }

    // Builder
    public static class Builder {
        private boolean exactEnd;
        private boolean sendHomeOnHit;
        private boolean singleDie;
        private boolean largeBoard;
        private boolean fourPlayers;
        private boolean undoEnabled;

        public Builder exactEnd(boolean val) { exactEnd = val; return this; }
        public Builder sendHomeOnHit(boolean val) { sendHomeOnHit = val; return this; }
        public Builder singleDie(boolean val) { singleDie = val; return this; }
        public Builder largeBoard(boolean val) { largeBoard = val; return this; }
        public Builder fourPlayers(boolean val) { fourPlayers = val; return this; }
        public Builder undoEnabled(boolean val) { undoEnabled = val; return this; }

        public GameConfig build() {
            return new GameConfig(exactEnd, sendHomeOnHit, singleDie, largeBoard, fourPlayers, undoEnabled);
        }
    }

    // Getters
    public boolean isExactEnd() { return exactEnd; }
    public boolean isSendHomeOnHit() { return sendHomeOnHit; }
    public boolean isSingleDie() { return singleDie; }
    public boolean isLargeBoard() { return largeBoard; }
    public boolean isFourPlayers() { return fourPlayers; }
    public boolean isUndoEnabled() { return undoEnabled; }
}