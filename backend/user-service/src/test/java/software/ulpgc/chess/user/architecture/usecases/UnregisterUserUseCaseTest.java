package software.ulpgc.chess.user.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.user.architecture.domain.UserNotFoundException;
import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;

import static org.junit.jupiter.api.Assertions.*;

public class UnregisterUserUseCaseTest {
    @Test
    void with_the_right_password_the_user_should_be_deleted() {
        FakeUserStore store = storeWithUser();
        new UnregisterUserUseCase(store, credentials()).execute("user1", "1234");
        assertThrows(UserNotFoundException.class, () -> store.load("user1"));
    }

    @Test
    void with_a_wrong_password_the_user_should_stay() {
        FakeUserStore store = storeWithUser();
        assertThrows(WrongPasswordException.class, () -> new UnregisterUserUseCase(store, credentials()).execute("user1", "wrong"));
        assertEquals("Carlita", store.load("user1").username());
    }

    @Test
    void unregistering_a_user_that_does_not_exist_should_fail() {
        assertThrows(UserNotFoundException.class, () -> new UnregisterUserUseCase(new FakeUserStore(), credentials()).execute("missing", "1234"));
    }

    private FakeUserStore storeWithUser() {
        FakeUserStore store = new FakeUserStore();
        store.save(new User("user1", "Carlita", "Carla", Gender.FEMALE, 20, "https://photo.png", "player1"));
        return store;
    }

    private FakeCredentialsClient credentials() {
        FakeCredentialsClient credentials = new FakeCredentialsClient();
        credentials.register("user1", "Carlita", "1234");
        return credentials;
    }
}
