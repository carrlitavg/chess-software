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
    void the_same_password_should_match() {
        assertTrue(credentials.hasPassword("Secret1"));
    }

    @Test
    void password_should_look_at_capitals() {
        assertFalse(credentials.hasPassword("secret1"));
    }
}
