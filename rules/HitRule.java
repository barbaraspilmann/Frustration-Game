package board.rules;

import board.players.Player;

public interface HitRule {
    void handleHit(Player attacker, Player victim);
}