package board.dices;

/**
 * Implementation of Dice that simulates rolling two 6-sided dice.
 * Returns a random number between 2 and 12 (sum of two dice).
 */
public class TwoDice implements Dice {
    @Override
    public int roll() {
        int die1 = (int) (Math.random() * 6) + 1;
        int die2 = (int) (Math.random() * 6) + 1;
        int result = die1 + die2; // 2-12
        System.out.printf("Rolled two dice: %d + %d = %d\n", die1, die2, result);
        return result;
    }
}