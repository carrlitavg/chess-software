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
}
