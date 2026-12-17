package software.ulpgc.chess.login.architecture.usecases;

import org.junit.jupiter.api.Test;
import software.ulpgc.chess.login.architecture.model.Credentials;

import static org.junit.jupiter.api.Assertions.*;

public class RegisterCredentialsUseCaseTest {
    @Test
    void credentials_should_be_saved_with_the_password_hashed() {
        FakeCredentialsStore store = new FakeCredentialsStore();
        new RegisterCredentialsUseCase(store, new FakePasswordHasher()).execute("user1", "Carlita", "1234");
        assertEquals(new Credentials("user1", "Carlita", "hashed-1234"), store.load("user1"));
    }
}
