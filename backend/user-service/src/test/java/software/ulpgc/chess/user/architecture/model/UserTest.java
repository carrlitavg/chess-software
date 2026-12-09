package software.ulpgc.chess.user.architecture.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserTest {
    @Test
    void user_should_keep_its_data() {
        User user = new User("1", "carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234", "p1");
        assertEquals("carlita", user.username());
        assertEquals(Gender.FEMALE, user.gender());
        assertEquals(20, user.age());
        assertEquals("p1", user.playerId());
    }

    @Test
    void users_with_same_data_should_be_equal() {
        assertEquals(new User("1", "carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234", "p1"),
                new User("1", "carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234", "p1"));
    }

    @Test
    void user_should_have_its_username_ignoring_case() {
        User user = new User("1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234", "p1");
        assertTrue(user.hasUsername("carlita"));
        assertTrue(user.hasUsername("CARLITA"));
        assertFalse(user.hasUsername("carla"));
    }

    @Test
    void user_should_have_its_password_respecting_case() {
        User user = new User("1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "Secret1", "p1");
        assertTrue(user.hasPassword("Secret1"));
        assertFalse(user.hasPassword("secret1"));
    }

    @Test
    void with_password_should_return_a_copy_with_the_new_password() {
        User user = new User("1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "old", "p1");
        User changed = user.withPassword("new");
        assertTrue(changed.hasPassword("new"));
        assertEquals("Carlita", changed.username());
        assertEquals("p1", changed.playerId());
    }

    @Test
    void with_profile_should_change_only_the_profile_data() {
        User user = new User("1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234", "p1");
        User changed = user.withProfile("Carla V", Gender.OTHER, 21, "https://new.png");
        assertEquals(new User("1", "Carlita", "Carla V", Gender.OTHER, 21, "https://new.png", "1234", "p1"), changed);
    }
}
