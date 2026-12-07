package software.ulpgc.chess.matches.architecture.model;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.clock.architecture.model.ClockMode;

import static org.junit.jupiter.api.Assertions.*;

class MatchTest {
    @Test
    void opened_match_is_waiting_without_black_player_nor_game() {
        Match match = Match.open("m1", "white", ClockMode.Blitz);
        assertTrue(match.isWaiting());
        assertNull(match.blackId());
        assertNull(match.gameId());
        assertEquals("white", match.whiteId());
        assertEquals(ClockMode.Blitz, match.clockMode());
    }

    @Test
    void joined_match_has_black_player_and_game_and_is_not_waiting() {
        Match match = Match.open("m1", "white", ClockMode.Blitz).join("black", "g1");
        assertFalse(match.isWaiting());
        assertEquals("black", match.blackId());
        assertEquals("g1", match.gameId());
        assertEquals("white", match.whiteId());
        assertEquals("m1", match.id());
    }

    @Test
    void new_match_is_not_finished() {
        Match match = Match.open("m1", "white", ClockMode.Blitz).join("black", "g1");
        assertFalse(match.isFinished());
        assertNull(match.winnerId());
    }

    @Test
    void when_white_leaves_black_wins() {
        Match match = Match.open("m1", "white", ClockMode.Blitz).join("black", "g1").leave("white");
        assertTrue(match.isFinished());
        assertEquals("black", match.winnerId());
    }

    @Test
    void when_black_leaves_white_wins() {
        Match match = Match.open("m1", "white", ClockMode.Blitz).join("black", "g1").leave("black");
        assertTrue(match.isFinished());
        assertEquals("white", match.winnerId());
    }

    @Test
    void has_player_is_true_only_for_white_and_black() {
        Match match = Match.open("m1", "white", ClockMode.Blitz).join("black", "g1");
        assertTrue(match.hasPlayer("white"));
        assertTrue(match.hasPlayer("black"));
        assertFalse(match.hasPlayer("other"));
    }

    @Test
    void joined_match_starts_with_white_turn() {
        Match match = Match.open("m1", "white", ClockMode.Blitz).join("black", "g1");
        assertTrue(match.isTurnOf("white"));
        assertFalse(match.isTurnOf("black"));
    }

    @Test
    void next_turn_passes_to_the_opponent() {
        Match match = Match.open("m1", "white", ClockMode.Blitz).join("black", "g1").nextTurn();
        assertTrue(match.isTurnOf("black"));
        assertFalse(match.isTurnOf("white"));
    }

    @Test
    void next_turn_twice_returns_to_white() {
        Match match = Match.open("m1", "white", ClockMode.Blitz).join("black", "g1").nextTurn().nextTurn();
        assertTrue(match.isTurnOf("white"));
    }
}
