package software.ulpgc.chess.user.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SqliteUserStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_the_same_user_it_saved() {
        SqliteUserStore store = new SqliteUserStore(folder.resolve("test.db"));
        User user = userWithUsername("carlita");
        store.save(user);
        assertEquals(user, store.load("user1"));
    }

    @Test
    void saving_again_should_replace_the_old_user() {
        SqliteUserStore store = new SqliteUserStore(folder.resolve("test.db"));
        store.save(userWithUsername("carlita"));
        User user = userWithUsername("carla");
        store.save(user);
        assertEquals(user, store.load("user1"));
    }

    @Test
    void loading_a_user_that_does_not_exist_should_fail() {
        SqliteUserStore store = new SqliteUserStore(folder.resolve("test.db"));
        assertThrows(UserNotFoundException.class, () -> store.load("missing"));
    }

    @Test
    void a_deleted_user_should_not_be_found() {
        SqliteUserStore store = new SqliteUserStore(folder.resolve("test.db"));
        store.save(userWithUsername("carlita"));
        store.delete("user1");
        assertThrows(UserNotFoundException.class, () -> store.load("user1"));
    }

    @Test
    void load_all_should_return_every_saved_user() {
        SqliteUserStore store = new SqliteUserStore(folder.resolve("test.db"));
        User user = userWithUsername("carlita");
        store.save(user);
        assertEquals(List.of(user), store.loadAll());
    }

    @Test
    void load_all_without_users_should_be_empty() {
        SqliteUserStore store = new SqliteUserStore(folder.resolve("empty"));
        assertEquals(List.of(), store.loadAll());
    }

    private User userWithUsername(String username) {
        return new User("user1", username, "Carla", Gender.FEMALE, 20, "https://photo.png", "1234", "player1");
    }
}
