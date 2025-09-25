import board.game.Game;
import board.game.GameConfig;
import board.dices.Dice;
import board.dices.FixedDice;

import java.util.List;

/**
 * Test class for verifying all variations of the Frustration game.
 * Tests different combinations of variations to ensure they work correctly together.
 */
public class VariationTester {

    public static void main(String[] args) {
        testBasicGame();
        testExactEndVariation();
        testSendHomeOnHitVariation();
        testSingleDieVariation();
        testLargeBoardVariation();
        testFourPlayersVariation();
        testUndoFeature();
        testCombinedVariations();
    }

    /**
     * Tests the basic game with no variations.
     */
    private static void testBasicGame() {
        System.out.println("\n=== Testing Basic Game ===");
        
        GameConfig config = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(false)
                .singleDie(false)
                .largeBoard(false)
                .fourPlayers(false)
                .undoEnabled(false)
                .build();
        
        // Use fixed dice for predictable testing
        Dice dice = new FixedDice(List.of(12, 12, 7, 8));
        Game game = new Game(config, dice);
        
        // Play until game is over
        while (!game.isGameOver()) {
            game.playTurn();
        }
        
        System.out.println("=== Basic Game Test Complete ===\n");
    }

    /**
     * Tests the exact end variation.
     */
    private static void testExactEndVariation() {
        System.out.println("\n=== Testing Exact End Variation ===");
        
        GameConfig config = new GameConfig.Builder()
                .exactEnd(true)
                .sendHomeOnHit(false)
                .singleDie(false)
                .largeBoard(false)
                .fourPlayers(false)
                .undoEnabled(false)
                .build();
        
        // Use fixed dice for predictable testing
        Dice dice = new FixedDice(List.of(8, 2, 3, 4, 9, 1, 1));
        Game game = new Game(config, dice);
        
        // Play until game is over
        while (!game.isGameOver()) {
            game.playTurn();
        }
        
        System.out.println("=== Exact End Variation Test Complete ===\n");
    }

    /**
     * Tests the send home on hit variation.
     */
    private static void testSendHomeOnHitVariation() {
        System.out.println("\n=== Testing Send Home on Hit Variation ===");
        
        GameConfig config = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(true)
                .singleDie(false)
                .largeBoard(false)
                .fourPlayers(false)
                .undoEnabled(false)
                .build();
        
        // Use fixed dice for predictable testing
        Dice dice = new FixedDice(List.of(8, 2, 3, 4, 9));
        Game game = new Game(config, dice);
        
        // Play until game is over
        while (!game.isGameOver()) {
            game.playTurn();
        }
        
        System.out.println("=== Send Home on Hit Variation Test Complete ===\n");
    }

    /**
     * Tests the single die variation.
     */
    private static void testSingleDieVariation() {
        System.out.println("\n=== Testing Single Die Variation ===");
        
        GameConfig config = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(false)
                .singleDie(true)
                .largeBoard(false)
                .fourPlayers(false)
                .undoEnabled(false)
                .build();
        
        // Use fixed dice for predictable testing
        Dice dice = new FixedDice(List.of(6, 6, 6, 6, 3, 4, 3, 4));
        Game game = new Game(config, dice);
        
        // Play until game is over
        while (!game.isGameOver()) {
            game.playTurn();
        }
        
        System.out.println("=== Single Die Variation Test Complete ===\n");
    }

    /**
     * Tests the large board variation.
     */
    private static void testLargeBoardVariation() {
        System.out.println("\n=== Testing Large Board Variation ===");
        
        GameConfig config = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(false)
                .singleDie(false)
                .largeBoard(true)
                .fourPlayers(false)
                .undoEnabled(false)
                .build();
        
        // Use fixed dice for predictable testing
        Dice dice = new FixedDice(List.of(12, 12, 12, 12, 12, 12, 4, 5));
        Game game = new Game(config, dice);
        
        // Play until game is over
        while (!game.isGameOver()) {
            game.playTurn();
        }
        
        System.out.println("=== Large Board Variation Test Complete ===\n");
    }

    /**
     * Tests the four players variation.
     */
    private static void testFourPlayersVariation() {
        System.out.println("\n=== Testing Four Players Variation ===");
        
        GameConfig config = new GameConfig.Builder()
                .exactEnd(true)
                .sendHomeOnHit(true)
                .singleDie(false)
                .largeBoard(true)
                .fourPlayers(true)
                .undoEnabled(false)
                .build();
        
        // Use fixed dice for predictable testing
        Dice dice = new FixedDice(List.of(
            12, 5, 2, 12, 7, 4, 2, 12, 3, 5, 2, 12, 5, 4, 4, 8, 2, 2, 12, 3
        ));
        Game game = new Game(config, dice);
        
        // Play until game is over
        while (!game.isGameOver()) {
            game.playTurn();
        }
        
        System.out.println("=== Four Players Variation Test Complete ===\n");
    }

    /**
     * Tests the undo feature.
     */
    private static void testUndoFeature() {
        System.out.println("\n=== Testing Undo Feature ===");
        
        GameConfig config = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(false)
                .singleDie(false)
                .largeBoard(false)
                .fourPlayers(false)
                .undoEnabled(true)
                .build();
        
        // Use fixed dice for predictable testing
        Dice dice = new FixedDice(List.of(12, 12, 7, 8));
        Game game = new Game(config, dice);
        
        // Play a few turns
        for (int i = 0; i < 2; i++) {
            game.playTurn();
        }
        
        // Undo the last move
        System.out.println("\nUndoing last move...");
        game.undoLastMove();
        
        // Continue playing
        while (!game.isGameOver()) {
            game.playTurn();
        }
        
        System.out.println("=== Undo Feature Test Complete ===\n");
    }

    /**
     * Tests a combination of multiple variations.
     */
    private static void testCombinedVariations() {
        System.out.println("\n=== Testing Combined Variations ===");
        
        GameConfig config = new GameConfig.Builder()
                .exactEnd(true)
                .sendHomeOnHit(true)
                .singleDie(true)
                .largeBoard(true)
                .fourPlayers(true)
                .undoEnabled(true)
                .build();
        
        // Use fixed dice for predictable testing
        Dice dice = new FixedDice(List.of(
            6, 5, 4, 3, 6, 5, 4, 3, 6, 5, 4, 3, 6, 5, 4, 3, 
            6, 5, 4, 3, 6, 5, 4, 3, 6, 5, 4, 3, 6, 5, 4, 3
        ));
        Game game = new Game(config, dice);
        
        // Play some turns
        for (int i = 0; i < 10; i++) {
            game.playTurn();
        }
        
        // Undo a move
        System.out.println("\nUndoing last move...");
        game.undoLastMove();
        
        // Continue playing
        for (int i = 0; i < 5; i++) {
            game.playTurn();
        }
        
        System.out.println("=== Combined Variations Test Complete ===\n");
    }
}
