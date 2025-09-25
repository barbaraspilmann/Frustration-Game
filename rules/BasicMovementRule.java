package board.rules;

import board.players.Player;

public class BasicMovementRule implements MovementRule {
    @Override
    public int calculateNewStepIndex(int currentStep, int roll, Player player) {
        if (currentStep == -1) { // Starting from home
            return roll - 1; // Convert to 0-based index
        }
        return currentStep + roll;
    }
}