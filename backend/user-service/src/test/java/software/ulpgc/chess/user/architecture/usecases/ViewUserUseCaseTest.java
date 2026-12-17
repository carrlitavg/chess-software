package software.ulpgc.chess.user.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;

import static org.junit.jupiter.api.Assertions.*;

public class ViewUserUseCaseTest {
    @Test
    void should_return_the_saved_user() {
        FakeUserStore store = new FakeUserStore();
        User user = new User("user1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "player1");
        store.save(user);
        assertEquals(user, new ViewUserUseCase(store).execute("user1"));
    }

    @Test
    void viewing_a_user_that_does_not_exist_should_fail() {
        assertThrows(UserNotFoundException.class, () -> new ViewUserUseCase(new FakeUserStore()).execute("missing"));
    }
}
