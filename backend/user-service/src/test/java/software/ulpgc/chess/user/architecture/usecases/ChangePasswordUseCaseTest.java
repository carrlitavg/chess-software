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
        new ChangePasswordUseCase(store).execute("user1", "1234", "abcd");
        assertTrue(store.load("user1").hasPassword("abcd"));
        assertFalse(store.load("user1").hasPassword("1234"));
    }

    @Test
    void with_a_wrong_password_it_should_not_change() {
        FileUserStore store = storeWithUser();
        assertThrows(WrongPasswordException.class, () -> new ChangePasswordUseCase(store).execute("user1", "wrong", "abcd"));
        assertTrue(store.load("user1").hasPassword("1234"));
    }

    private FileUserStore storeWithUser() {
        FileUserStore store = new FileUserStore(folder);
        store.save(new User("user1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234", "player1"));
        return store;
    }
}
