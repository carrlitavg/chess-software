package software.ulpgc.chess.user.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.infrastructure.adapters.FileUserStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ChangePasswordUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void with_the_right_password_it_should_change() {
        FileUserStore store = storeWithUser();
        new ChangePasswordUseCase(store, new FakePasswordHasher()).execute("user1", "1234", "abcd");
        assertEquals("hashed-abcd", store.load("user1").password());
    }

    @Test
    void with_a_wrong_password_it_should_not_change() {
        FileUserStore store = storeWithUser();
        assertThrows(WrongPasswordException.class, () -> new ChangePasswordUseCase(store, new FakePasswordHasher()).execute("user1", "wrong", "abcd"));
        assertEquals("hashed-1234", store.load("user1").password());
    }

    private FileUserStore storeWithUser() {
        FileUserStore store = new FileUserStore(folder);
        store.save(new User("user1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "hashed-1234", "player1"));
        return store;
    }
}
