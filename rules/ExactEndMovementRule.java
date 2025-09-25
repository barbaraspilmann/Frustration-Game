package board.rules;

import board.players.Player;

public class ExactEndMovementRule implements MovementRule {
    @Override
    public int calculateNewStepIndex(int currentStep, int roll, Player player) {
        if (currentStep == -1) { // Starting from home
            return roll - 1; // Convert to 0-based index
        }
        
        int newStep = currentStep + roll;
        int maxStep = player.getMaxStepIndex();
        
        // If we've reached or passed the end position
        if (newStep > maxStep) {
            // Calculate the "bounce back" - how many steps to move back from the end
            int overshoot = newStep - maxStep;
            newStep = maxStep - overshoot;
            
            // If we bounce back too far (before our current position), stay at current position
            if (newStep < currentStep) {
                newStep = currentStep;
            }
        }
        
        return newStep;
    }
}