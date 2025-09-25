package board.dices;

/**
 * Implementation of Dice that simulates rolling a single 6-sided die.
 * Returns a random number between 1 and 6.
 */
public class SingleDie implements Dice {
    @Override
    public int roll() {
        int result = (int) (Math.random() * 6) + 1; // 1-6
        System.out.printf("Rolled a single die: %d\n", result);
        return result;
    }
}