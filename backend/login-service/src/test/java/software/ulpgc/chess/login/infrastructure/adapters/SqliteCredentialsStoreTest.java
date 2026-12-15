package software.ulpgc.chess.login.infrastructure.adapters;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import software.ulpgc.chess.login.architecture.domain.CredentialsNotFoundException;
import software.ulpgc.chess.login.architecture.model.Credentials;

import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SqliteCredentialsStoreTest {
    @TempDir
    Path folder;

    @Test
    void should_load_the_same_credentials_it_saved() {
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("test.db"));
        store.save(new Credentials("user1", "carlita", "hashed-1234"));
        assertEquals(new Credentials("user1", "carlita", "hashed-1234"), store.load("user1"));
    }

    @Test
    void load_all_should_return_every_saved_credentials() {
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("test.db"));
        store.save(new Credentials("user1", "carlita", "hashed-1234"));
        assertEquals(List.of(new Credentials("user1", "carlita", "hashed-1234")), store.loadAll());
    }

    @Test
    void loading_credentials_that_do_not_exist_should_fail() {
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("test.db"));
        assertThrows(CredentialsNotFoundException.class, () -> store.load("missing"));
    }

    @Test
    void deleted_credentials_should_not_be_found() {
        SqliteCredentialsStore store = new SqliteCredentialsStore(folder.resolve("test.db"));
        store.save(new Credentials("user1", "carlita", "hashed-1234"));
        store.delete("user1");
        assertThrows(CredentialsNotFoundException.class, () -> store.load("user1"));
    }
}
