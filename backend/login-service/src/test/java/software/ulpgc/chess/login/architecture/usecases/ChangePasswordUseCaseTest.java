package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.login.architecture.domain.CredentialsNotFoundException;
import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.model.Credentials;

import static org.junit.jupiter.api.Assertions.*;

public class ChangePasswordUseCaseTest {
    @Test
    void with_the_right_password_it_should_change() {
        FakeCredentialsStore store = storeWithCredentials();
        new ChangePasswordUseCase(store, new FakePasswordHasher()).execute("user1", "1234", "abcd");
        assertEquals("hashed-abcd", store.load("user1").password());
    }

    @Test
    void with_a_wrong_password_it_should_not_change() {
        FakeCredentialsStore store = storeWithCredentials();
        assertThrows(WrongCredentialsException.class, () -> new ChangePasswordUseCase(store, new FakePasswordHasher()).execute("user1", "wrong", "abcd"));
        assertEquals("hashed-1234", store.load("user1").password());
    }

    @Test
    void changing_the_password_of_a_user_that_does_not_exist_should_fail() {
        ChangePasswordUseCase useCase = new ChangePasswordUseCase(storeWithCredentials(), new FakePasswordHasher());
        assertThrows(CredentialsNotFoundException.class, () -> useCase.execute("missing", "1234", "abcd"));
    }

    private FakeCredentialsStore storeWithCredentials() {
        FakeCredentialsStore store = new FakeCredentialsStore();
        store.save(new Credentials("user1", "Carlita", "hashed-1234"));
        return store;
    }
}
