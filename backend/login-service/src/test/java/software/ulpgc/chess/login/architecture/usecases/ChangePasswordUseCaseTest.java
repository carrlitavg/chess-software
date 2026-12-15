package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.domain.CredentialsNotFoundException;
import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.infrastructure.adapters.SqliteCredentialsStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class ChangePasswordUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void with_the_right_password_it_should_change() {
        SqliteCredentialsStore store = storeWithCredentials();
        new ChangePasswordUseCase(store, new FakePasswordHasher()).execute("user1", "1234", "abcd");
        assertEquals("hashed-abcd", store.load("user1").password());
    }

    @Test
    void with_a_wrong_password_it_should_not_change() {
        SqliteCredentialsStore store = storeWithCredentials();
        assertThrows(WrongCredentialsException.class, () -> new ChangePasswordUseCase(store, new FakePasswordHasher()).execute("user1", "wrong", "abcd"));
        assertEquals("hashed-1234", store.load("user1").password());
    }

    @Test
    void changing_the_password_of_a_user_that_does_not_exist_should_fail() {
        ChangePasswordUseCase useCase = new ChangePasswordUseCase(storeWithCredentials(), new FakePasswordHasher());
        assertThrows(CredentialsNotFoundException.class, () -> useCase.execute("missing", "1234", "abcd"));
    }

    private SqliteCredentialsStore storeWithCredentials() {
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("test.db"));
        store.save(new Credentials("user1", "Carlita", "hashed-1234"));
        return store;
    }
}
