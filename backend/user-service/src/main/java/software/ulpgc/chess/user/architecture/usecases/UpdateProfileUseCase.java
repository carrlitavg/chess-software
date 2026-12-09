package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.domain.WrongPasswordException;
import software.ulpgc.chess.user.architecture.model.Gender;
import software.ulpgc.chess.user.architecture.model.User;
import software.ulpgc.chess.user.architecture.ports.UserStore;

public class UpdateProfileUseCase {
    private final UserStore store;

    public UpdateProfileUseCase(UserStore store) {
        this.store = store;
    }

    public void execute(String id, String password, String name, Gender gender, int age, String photo) {
        if (!userOf(id).hasPassword(password)) {
            throw new WrongPasswordException("Wrong password for user: " + id);
        }
        store.save(userOf(id).withProfile(name, gender, age, photo));
    }

    private User userOf(String id) {
        return store.load(id);
    }
}
