package software.ulpgc.chess.user.architecture.ports;

import software.ulpgc.chess.user.architecture.model.User;

public interface UserStore {
    void save(User user);
    User load(String id);
    void delete(String id);
}
