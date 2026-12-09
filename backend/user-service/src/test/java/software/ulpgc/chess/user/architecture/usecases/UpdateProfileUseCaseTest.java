package software.ulpgc.chess.user.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.infrastructure.adapters.FileUserStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateProfileUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void with_the_right_password_the_profile_should_change() {
        FileUserStore store = storeWithUser();
        new UpdateProfileUseCase(store).execute("user1", "1234", "Carla V", Gender.OTHER, 21, "https://new.png");
        assertEquals(new User("user1", "Carlita", "Carla V", Gender.OTHER, 21, "https://new.png", "1234", "player1"), store.load("user1"));
    }

    @Test
    void with_a_wrong_password_the_profile_should_not_change() {
        FileUserStore store = storeWithUser();
        assertThrows(WrongPasswordException.class, () -> new UpdateProfileUseCase(store).execute("user1", "wrong", "Carla V", Gender.OTHER, 21, "https://new.png"));
        assertEquals("Carla", store.load("user1").name());
    }

    private FileUserStore storeWithUser() {
        FileUserStore store = new FileUserStore(folder);
        store.save(new User("user1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234", "player1"));
        return store;
    }
}
