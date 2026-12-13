package software.ulpgc.chess.login.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class SessionTest {
    private static final long DAY = 24 * 60 * 60 * 1000;

    @Test
    void a_session_used_today_should_not_be_expired() {
        assertFalse(new Session("session1", "user1", 0).isExpiredAt(DAY));
    }

    @Test
    void a_session_not_used_in_more_than_90_days_should_be_expired() {
        assertTrue(new Session("session1", "user1", 0).isExpiredAt(91 * DAY));
    }

    @Test
    void touching_a_session_should_renew_its_last_access() {
        assertEquals(new Session("session1", "user1", 91 * DAY), new Session("session1", "user1", 0).touchedAt(91 * DAY));
    }
}
