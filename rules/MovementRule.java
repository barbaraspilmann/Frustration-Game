package board.rules;

import board.players.Player;

public interface MovementRule {
    int calculateNewStepIndex(int currentStepIndex, int roll, Player player);
}