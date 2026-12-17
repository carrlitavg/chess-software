package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.login.architecture.domain.SessionNotFoundException;
import software.ulpgc.chess.login.architecture.model.Credentials;
import software.ulpgc.chess.login.architecture.model.Session;

import static org.junit.jupiter.api.Assertions.*;

public class ViewSessionUseCaseTest {
    @Test
    void should_return_the_user_of_the_session() {
        FakeSessionStore store = new FakeSessionStore();
        store.save(new Session("session1", "user1", System.currentTimeMillis()));
        assertEquals("user1", new ViewSessionUseCase(store, credentials()).execute("session1"));
    }

    @Test
    void viewing_a_session_that_does_not_exist_should_fail() {
        ViewSessionUseCase view = new ViewSessionUseCase(new FakeSessionStore(), credentials());
        assertThrows(SessionNotFoundException.class, () -> view.execute("missing"));
    }

    @Test
    void a_session_of_a_user_that_no_longer_exists_should_fail() {
        FakeSessionStore store = new FakeSessionStore();
        store.save(new Session("session1", "deletedUser", System.currentTimeMillis()));
        ViewSessionUseCase view = new ViewSessionUseCase(store, credentials());
        assertThrows(SessionNotFoundException.class, () -> view.execute("session1"));
    }

    @Test
    void a_session_not_used_in_more_than_90_days_should_fail() {
        FakeSessionStore store = new FakeSessionStore();
        store.save(new Session("session1", "user1", 0));
        ViewSessionUseCase view = new ViewSessionUseCase(store, credentials());
        assertThrows(SessionNotFoundException.class, () -> view.execute("session1"));
    }

    @Test
    void viewing_a_session_should_renew_its_last_access() {
        FakeSessionStore store = new FakeSessionStore();
        store.save(new Session("session1", "user1", System.currentTimeMillis() - 1000));
        long before = store.load("session1").lastAccess();
        new ViewSessionUseCase(store, credentials()).execute("session1");
        assertTrue(store.load("session1").lastAccess() > before);
    }

    private FakeCredentialsStore credentials() {
        FakeCredentialsStore store = new FakeCredentialsStore();
        store.save(new Credentials("user1", "Carlita", "hashed-1234"));
        return store;
    }
}
