package software.ulpgc.chess.user.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.user.architecture.domain.InvalidSessionException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.infrastructure.adapters.FileUserStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class UpdateProfileUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void with_the_session_of_the_user_the_profile_should_change() {
        FileUserStore store = storeWithUser();
        new UpdateProfileUseCase(store, new FakeSessionClient()).execute("user1", "session1", "Carla V", Gender.OTHER, 21, "https://new.png");
        assertEquals(new User("user1", "Carlita", "Carla V", Gender.OTHER, 21, "https://new.png", "1234", "player1"), store.load("user1"));
    }

    @Test
    void with_an_invalid_session_the_profile_should_not_change() {
        FileUserStore store = storeWithUser();
        assertThrows(InvalidSessionException.class, () -> new UpdateProfileUseCase(store, new FakeSessionClient()).execute("user1", "wrong", "Carla V", Gender.OTHER, 21, "https://new.png"));
        assertEquals("Carla", store.load("user1").name());
    }

    @Test
    void with_the_session_of_another_user_the_profile_should_not_change() {
        FileUserStore store = storeWithUser();
        store.save(new User("user2", "Pepe", "Pepe", Gender.MALE, 22, "https://pepe.png", "5678", "player2"));
        assertThrows(InvalidSessionException.class, () -> new UpdateProfileUseCase(store, new FakeSessionClient()).execute("user2", "session1", "Hacked", Gender.OTHER, 1, "x"));
        assertEquals("Pepe", store.load("user2").name());
    }

    private FileUserStore storeWithUser() {
        FileUserStore store = new FileUserStore(folder);
        store.save(new User("user1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "1234", "player1"));
        return store;
    }
}
