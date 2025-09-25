package board.game;

import board.board.BasicBoard;
import board.board.LargeBoard;
import board.rules.*;
import board.players.Player;
import board.board.Board;
import board.dices.Dice;

import java.util.List;
import java.util.Stack;

/**
 * Main game class that manages the game state and logic.
 * Supports all variations including four players and undo feature.
 */
public class Game {
    private final List<Player> players;
    private final Board board;
    private final Dice dice;
    private final MovementRule movementRule;
    private final HitRule hitRule;
    private final GameConfig config;
    private int currentPlayerIndex;
    private boolean gameOver;
    private int turnCount;
    private static final int MAX_TURNS = 500;
    
    // Stack to store game states for undo feature
    private final Stack<GameMemento> mementoStack;

    public Game(GameConfig config, Dice dice) {
        this.config = config;
        this.board = config.isLargeBoard()
                ? new LargeBoard()
                : new BasicBoard();
        this.dice = dice;

        // Initialize players based on configuration
        if (config.isFourPlayers()) {
            this.players = List.of(
                    new Player("Red", getPlayerPath("Red", board)),
                    new Player("Blue", getPlayerPath("Blue", board)),
                    new Player("Green", getPlayerPath("Green", board)),
                    new Player("Yellow", getPlayerPath("Yellow", board))
            );
        } else {
            this.players = List.of(
                    new Player("Red", getPlayerPath("Red", board)),
                    new Player("Blue", getPlayerPath("Blue", board))
            );
        }

        this.movementRule = config.isExactEnd()
                ? new ExactEndMovementRule()
                : new BasicMovementRule();

        this.hitRule = config.isSendHomeOnHit()
                ? new SendHomeHitRule()
                : new NoHitRule();

        this.currentPlayerIndex = 0;
        this.gameOver = false;
        this.turnCount = 0;
        
        // Initialize memento stack for undo feature
        this.mementoStack = new Stack<>();
        
        // Save initial state
        if (config.isUndoEnabled()) {
            saveState();
        }

        printGameConfiguration();
    }

    private void printGameConfiguration() {
        System.out.println("Starting game with configuration:");
        System.out.println("Board type: " + (config.isLargeBoard() ? "Large" : "Basic"));
        System.out.println("Main positions: " + board.getMainPositions());
        System.out.println("Tail length: " + board.getTailLength());
        System.out.println("Players: " + players.stream()
                .map(Player::getColor)
                .toList());
        System.out.println("Exact end required: " + config.isExactEnd());
        System.out.println("Send home on hit: " + config.isSendHomeOnHit());
        System.out.println("Dice used: " + (config.isSingleDie() ? "Single die" : "Two dice"));
        System.out.println("-----");
    }

    public void playTurn() {
        if (gameOver || turnCount++ > MAX_TURNS) {
            if (turnCount > MAX_TURNS) {
                System.out.println("Game ended in draw after " + MAX_TURNS + " turns");
                gameOver = true;
            }
            return;
        }

        // Save state before making any changes if undo is enabled
        if (config.isUndoEnabled()) {
            saveState();
        }

        Player currentPlayer = players.get(currentPlayerIndex);
        currentPlayer.incrementTurn();

        int roll = dice.roll();
        int oldStep = currentPlayer.getStepIndex();
        int newStep = movementRule.calculateNewStepIndex(oldStep, roll, currentPlayer);

        // Apply movement rules with boundary checking
        if (newStep > currentPlayer.getMaxStepIndex()) {
            if (config.isExactEnd()) {
                // In exact end mode, if we overshoot, we need to "bounce back"
                int overshoot = newStep - currentPlayer.getMaxStepIndex();
                newStep = currentPlayer.getMaxStepIndex() - overshoot;
                
                // If we bounce back too far, stay at the current position
                if (newStep < oldStep) {
                    newStep = oldStep;
                }
            } else {
                // In basic mode, just land on the end position
                newStep = currentPlayer.getMaxStepIndex();
            }
        }

        currentPlayer.moveToStepIndex(newStep);

        // Handle hits before checking win condition
        handleHitLogic(currentPlayer, newStep);

        printTurnResults(currentPlayer, roll, oldStep, newStep);

        // Check win condition after handling hits
        checkWinCondition(currentPlayer, newStep);

        currentPlayerIndex = (currentPlayerIndex + 1) % players.size();
    }

    private void handleHitLogic(Player currentPlayer, int newStep) {
        if (!config.isSendHomeOnHit()) return;

        // Only check for hits if the current player is not in their tail
        if (currentPlayer.isInTail()) return;

        int currentBoardPosition = currentPlayer.getBoardPosition();
        
        for (Player victim : players) {
            // Check if victim is not the current player, is on the same board position,
            // and neither player is in their tail
            if (victim != currentPlayer &&
                    victim.getBoardPosition() == currentBoardPosition &&
                    !victim.isInTail()) {

                hitRule.handleHit(currentPlayer, victim);
                System.out.printf("  %s HIT! %s was sent home!\n",
                        currentPlayer.getColorizedName(),
                        victim.getColorizedName());
            }
        }
    }

    private void printTurnResults(Player player, int roll, int oldStep, int newStep) {
        System.out.printf("%s's turn (roll: %d):\n",
                player.getColorizedName(), roll);
        System.out.printf("  %s moved from %s to %s\n",
                player.getColorizedName(),
                formatStep(oldStep, player),
                formatStep(newStep, player));
    }

    private void checkWinCondition(Player player, int newStep) {
        boolean won = false;

        if (config.isExactEnd()) {
            // In exact end mode, player must land exactly on the end position
            won = (newStep == player.getMaxStepIndex());
        } else {
            // In basic mode, reaching or passing the end position counts as winning
            // This means either:
            // 1. The player is at the end position, or
            // 2. The player has reached the end of their tail
            won = (newStep == player.getMaxStepIndex()) || 
                  (player.isInTail() && newStep >= player.getMaxStepIndex());
        }

        if (won) {
            System.out.printf("\n!!! %s WINS in %d moves !!!\n",
                    player.getColorizedName(),
                    player.getTurns());
            System.out.printf("Total plays: %d\n",
                    players.stream().mapToInt(Player::getTurns).sum());
            gameOver = true;
        }
    }

    private String formatStep(int stepIndex, Player player) {
        if (stepIndex == -1) return "HOME";
        if (stepIndex == player.getMaxStepIndex()) return "END";
        if (stepIndex >= player.getTailStartIndex()) {
            int tailPos = stepIndex - player.getTailStartIndex() + 1;
            return "TAIL (Position " + tailPos + ")";
        }
        return "Position " + player.getPositionFromStep(stepIndex);
    }

    /**
     * Generates a path array for a player based on their color and the board.
     * The path represents the sequence of positions the player will move through.
     * 
     * @param playerColor The color of the player (Red, Blue, Green, or Yellow)
     * @param board The game board
     * @return An array representing the player's path around the board
     */
    private int[] getPlayerPath(String playerColor, Board board) {
        int main = board.getMainPositions();
        int tail = board.getTailLength();
        int[] path = new int[main + tail];
        
        // Get the home position for this player color
        int homePosition = board.getHomePosition(playerColor);
        
        // Calculate the offset based on home position (0-indexed)
        int offset = homePosition - 1;
        
        // Generate the main path - starting from home position and moving clockwise
        for (int i = 0; i < main; i++) {
            path[i] = ((i + offset) % main) + 1;
        }
        
        // Generate the tail path
        for (int i = 0; i < tail; i++) {
            path[main + i] = (i + 1);
        }
        
        return path;
    }
    
    /**
     * Saves the current game state to the memento stack.
     * This allows for undoing moves later.
     */
    private void saveState() {
        GameMemento memento = new GameMemento(players, currentPlayerIndex);
        mementoStack.push(memento);
    }
    
    /**
     * Undoes the last move by restoring the previous game state.
     * Returns true if the undo was successful, false otherwise.
     */
    public boolean undoLastMove() {
        if (!config.isUndoEnabled() || mementoStack.isEmpty()) {
            System.out.println("Cannot undo - undo is not enabled or no moves to undo.");
            return false;
        }
        
        GameMemento memento = mementoStack.pop();
        restoreFromMemento(memento);
        
        System.out.println("Undo successful - reverted to previous state.");
        printPlayerPositions();
        return true;
    }
    
    /**
     * Restores the game state from a memento.
     */
    private void restoreFromMemento(GameMemento memento) {
        List<GameMemento.PlayerState> playerStates = memento.getPlayerStates();
        
        // Restore each player's state
        for (int i = 0; i < players.size(); i++) {
            Player player = players.get(i);
            GameMemento.PlayerState state = playerStates.get(i);
            
            // Verify this is the correct player
            if (player.getColor().equals(state.getColor())) {
                player.setPosition(state.getStepIndex());
                // Reset turns to previous value
                while (player.getTurns() > state.getTurns()) {
                    player.decrementTurn();
                }
            }
        }
        
        // Restore current player index
        currentPlayerIndex = memento.getCurrentPlayerIndex();
        
        // Reset game over flag if it was set
        gameOver = false;
    }
    
    /**
     * Prints the current position of all players.
     * Used after undoing a move to show the new state.
     */
    private void printPlayerPositions() {
        System.out.println("Current player positions:");
        for (Player player : players) {
            System.out.println("  " + player);
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public Player getWinner() {
        if (!gameOver) return null;
        return players.stream()
                .filter(p -> {
                    if (config.isExactEnd()) {
                        // In exact end mode, player must be exactly at the end
                        return p.isAtEnd();
                    } else {
                        // In basic mode, player must either be at the end or have reached/passed it
                        return p.isAtEnd() || (p.isInTail() && p.getStepIndex() >= p.getMaxStepIndex());
                    }
                })
                .findFirst()
                .orElse(null);
    }

    public List<Player> getPlayers() {
        return players;
    }
}
