package software.ulpgc.chess.login.infrastructure.adapters;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Pbkdf2PasswordHasherTest {
    private final Pbkdf2PasswordHasher hasher = new Pbkdf2PasswordHasher();

    @Test
    void the_hash_should_not_contain_the_password() {
        assertFalse(hasher.hash("Secret1").contains("Secret1"));
    }

    @Test
    void the_same_password_should_match_its_hash() {
        assertTrue(hasher.matches("Secret1", hasher.hash("Secret1")));
    }

    @Test
    void a_different_password_should_not_match() {
        assertFalse(hasher.matches("secret1", hasher.hash("Secret1")));
    }

    @Test
    void the_same_password_should_give_different_hashes() {
        assertNotEquals(hasher.hash("Secret1"), hasher.hash("Secret1"));
    }
}
