package board.dices;

import java.util.List;

public class FixedDice implements Dice {
    private final List<Integer> rolls;
    private int index = 0;

    public FixedDice(List<Integer> rolls) {
        this.rolls = rolls;
    }

    @Override
    public int roll() {
        if (index < rolls.size()) {
            return rolls.get(index++);
        } else {
            return 1; // fallback if out of rolls
        }
    }

    // Optional: reset between tests
    public void reset() {
        index = 0;
    }
}
