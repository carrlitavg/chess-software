package software.ulpgc.chess.login.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CredentialsTest {
    private final Credentials credentials = new Credentials("user1", "Carlita", "Secret1");

    @Test
    void username_should_match_without_looking_at_capitals() {
        assertTrue(credentials.hasUsername("carlita"));
    }

    @Test
    void a_different_username_should_not_match() {
        assertFalse(credentials.hasUsername("carla"));
    }

    @Test
    void with_password_should_change_only_the_password() {
        assertEquals(new Credentials("user1", "Carlita", "Secret2"), credentials.withPassword("Secret2"));
    }
}
