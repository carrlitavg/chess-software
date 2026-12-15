package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.infrastructure.adapters.SqliteCredentialsStore;

import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.*;

public class RegisterCredentialsUseCaseTest {
    @TempDir
    Path folder;

    @Test
    void credentials_should_be_saved_with_the_password_hashed() {
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("test.db"));
        new RegisterCredentialsUseCase(store, new FakePasswordHasher()).execute("user1", "Carlita", "1234");
        assertEquals(new Credentials("user1", "Carlita", "hashed-1234"), store.load("user1"));
    }
}
