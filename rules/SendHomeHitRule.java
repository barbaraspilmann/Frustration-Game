package board.rules;

import board.players.Player;

/**
 * Implementation of HitRule that sends the victim player back to their home position
 * when hit by another player.
 */
public class SendHomeHitRule implements HitRule {
    @Override
    public void handleHit(Player hitter, Player victim) {
        // Send victim back to home position (step index -1)
        victim.moveToStepIndex(-1);
        
        // Print a message indicating the hit
        System.out.printf("  %s was sent back to HOME!\n", 
                victim.getColorizedName());
    }
}