import board.game.Game;
import board.game.GameConfig;
import board.dices.FixedDice;
import board.players.Player;

import java.util.List;

public class ScenarioTester {

    public static void main(String[] args) {
        testBasicWin();
        testExactEndWin();
        testHitWithSendHome();
        testTailEntry();
    }

    private static void testBasicWin() {
        System.out.println("Test 1: Basic Win (no exact end)");

        GameConfig config = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(false)
                .singleDie(false)
                .largeBoard(false)
                .build();

        Game game = new Game(config, new FixedDice(List.of(12, 12, 7, 8)));
        while (!game.isGameOver()) game.playTurn();

        Player winner = game.getWinner();
        int winnerTurns = winner != null ? winner.getStepIndex() + 1 : -1;
        String winnerColor = winner != null ? winner.getColor() : "None";

        System.out.println(winnerColor.equals("Blue") && winnerTurns == 2
                ? "✅ Passed"
                : "❌ Failed: Expected Blue to win in 2 turns, got " + winnerColor + " in " + winnerTurns);
        System.out.println();
    }

    private static void testExactEndWin() {
        System.out.println("Test 2: Exact End Rule");

        GameConfig config = new GameConfig.Builder()
                .exactEnd(true)
                .sendHomeOnHit(false)
                .singleDie(false)
                .largeBoard(false)
                .build();

        Game game = new Game(config, new FixedDice(List.of(8, 2, 3, 4, 9)));
        while (!game.isGameOver()) game.playTurn();

        Player winner = game.getWinner();
        boolean correctWin = winner != null && winner.getStepIndex() == winner.getMaxStepIndex();

        System.out.println(winner != null && winner.getColor().equals("Red") && correctWin
                ? "✅ Passed"
                : "❌ Failed: Expected Red to land exactly on END. Got " +
                (winner == null ? "None" : winner.getColor() + " at " + winner.getStepIndex()));
        System.out.println();
    }

    private static void testHitWithSendHome() {
        System.out.println("Test 3: Hit Sends Opponent Home");

        GameConfig config = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(true)
                .singleDie(false)
                .largeBoard(false)
                .build();

        Game game = new Game(config, new FixedDice(List.of(8, 2, 3, 4, 9)));
        while (!game.isGameOver()) game.playTurn();

        Player red = game.getPlayers().get(0);
        Player blue = game.getPlayers().get(1);
        Player winner = game.getWinner();

        boolean blueWasSentHome = blue.getStepIndex() == 0;

        System.out.println(winner != null && winner.getColor().equals("Red") && blueWasSentHome
                ? "✅ Passed"
                : "❌ Failed: Expected Red to win and Blue to be sent home. Got " +
                (winner == null ? "None" : winner.getColor()) + ", Blue at " + blue.getStepIndex());
        System.out.println();
    }

    private static void testTailEntry() {
        System.out.println("Test 4: Tail Transition Logic");

        GameConfig config = new GameConfig.Builder()
                .exactEnd(false)
                .sendHomeOnHit(false)
                .singleDie(false)
                .largeBoard(false)
                .build();

        Game game = new Game(config, new FixedDice(List.of(12, 12, 7, 5, 3, 3)));
        while (!game.isGameOver()) game.playTurn();

        Player red = game.getPlayers().get(0);
        boolean inTail = red.getStepIndex() >= red.getTailStartIndex();

        System.out.println(inTail
                ? "✅ Passed"
                : "❌ Failed: Expected Red to be in the tail, stepIndex: " + red.getStepIndex());
        System.out.println();
    }
}
