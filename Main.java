import board.game.Game;
import board.game.GameConfig;
import board.dices.Dice;
import board.dices.SingleDie;
import board.dices.TwoDice;

public class Main {
    public static void main(String[] args) {
        // Basic game with standard rules
        GameConfig standardConfig = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(true)
                .singleDie(false)
                .largeBoard(false)
                .build();
        playGame(standardConfig);

        // Large board with exact end requirement
        GameConfig exactConfig = new GameConfig.Builder()
                .exactEnd(true)
                .sendHomeOnHit(true)
                .singleDie(true)
                .largeBoard(true)
                .build();
        playGame(exactConfig);

        // No hits version
        GameConfig peacefulConfig = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(false)
                .singleDie(false)
                .largeBoard(false)
                .build();
        playGame(peacefulConfig);
    }

    private static void playGame(GameConfig config) {
        System.out.println("\n=== Starting a new game ===");

        Dice dice = config.isSingleDie() ? new SingleDie() : new TwoDice();
        Game game = new Game(config, dice);

        while (!game.isGameOver()) {
            game.playTurn();
        }

        System.out.println("=== Game over ===\n");
    }
}
