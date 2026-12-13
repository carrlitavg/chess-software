package software.ulpgc.chess.user.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.infrastructure.adapters.FileUserStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class UnregisterUserUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void with_the_right_password_the_user_should_be_deleted() {
        FileUserStore store = storeWithUser();
        new UnregisterUserUseCase(store, new FakePasswordHasher()).execute("user1", "1234");
        assertThrows(UserNotFoundException.class, () -> store.load("user1"));
    }

    @Test
    void with_a_wrong_password_the_user_should_stay() {
        FileUserStore store = storeWithUser();
        assertThrows(WrongPasswordException.class, () -> new UnregisterUserUseCase(store, new FakePasswordHasher()).execute("user1", "wrong"));
        assertEquals("Carlita", store.load("user1").username());
    }

    @Test
    void unregistering_a_user_that_does_not_exist_should_fail() {
        assertThrows(UserNotFoundException.class, () -> new UnregisterUserUseCase(new FileUserStore(folder), new FakePasswordHasher()).execute("missing", "1234"));
    }

    private FileUserStore storeWithUser() {
        FileUserStore store = new FileUserStore(folder);
        store.save(new User("user1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "hashed-1234", "player1"));
        return store;
    }
}
