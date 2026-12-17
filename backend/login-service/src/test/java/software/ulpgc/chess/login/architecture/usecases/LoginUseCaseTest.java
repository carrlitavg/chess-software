package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.model.Credentials;

import static org.junit.jupiter.api.Assertions.*;

public class LoginUseCaseTest {
    @Test
    void with_the_right_credentials_a_session_of_the_user_should_be_saved() {
        FakeSessionStore sessions = new FakeSessionStore();
        String id = new LoginUseCase(credentials(), sessions, new FakePasswordHasher()).execute("carlita", "1234");
        assertEquals("user1", sessions.load(id).userId());
    }

    @Test
    void with_a_wrong_password_login_should_fail() {
        LoginUseCase login = new LoginUseCase(credentials(), new FakeSessionStore(), new FakePasswordHasher());
        assertThrows(WrongCredentialsException.class, () -> login.execute("Carlita", "wrong"));
    }

    @Test
    void with_a_username_that_does_not_exist_login_should_fail() {
        LoginUseCase login = new LoginUseCase(credentials(), new FakeSessionStore(), new FakePasswordHasher());
        assertThrows(WrongCredentialsException.class, () -> login.execute("nobody", "1234"));
    }

    private FakeCredentialsStore credentials() {
        FakeCredentialsStore store = new FakeCredentialsStore();
        store.save(new Credentials("user1", "Carlita", "hashed-1234"));
        return store;
    }
}
