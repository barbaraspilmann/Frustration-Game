package board.rules;

import board.players.Player;

public class NoHitRule implements HitRule {
    @Override
    public void handleHit(Player hitter, Player victim) {
        // No action - hits don't affect players
    }
}