package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.domain.CredentialsNotFoundException;
import software.ulpgc.chess.login.architecture.domain.WrongCredentialsException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.infrastructure.adapters.SqliteCredentialsStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class DeleteCredentialsUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void with_the_right_password_the_credentials_should_be_deleted() {
        SqliteCredentialsStore store = storeWithCredentials();
        new DeleteCredentialsUseCase(store, new FakePasswordHasher()).execute("user1", "1234");
        assertThrows(CredentialsNotFoundException.class, () -> store.load("user1"));
    }

    @Test
    void with_a_wrong_password_the_credentials_should_stay() {
        SqliteCredentialsStore store = storeWithCredentials();
        assertThrows(WrongCredentialsException.class, () -> new DeleteCredentialsUseCase(store, new FakePasswordHasher()).execute("user1", "wrong"));
        assertEquals("Carlita", store.load("user1").username());
    }

    @Test
    void deleting_credentials_that_do_not_exist_should_fail() {
        DeleteCredentialsUseCase useCase = new DeleteCredentialsUseCase(storeWithCredentials(), new FakePasswordHasher());
        assertThrows(CredentialsNotFoundException.class, () -> useCase.execute("missing", "1234"));
    }

    private SqliteCredentialsStore storeWithCredentials() {
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("test.db"));
        store.save(new Credentials("user1", "Carlita", "hashed-1234"));
        return store;
    }
}
