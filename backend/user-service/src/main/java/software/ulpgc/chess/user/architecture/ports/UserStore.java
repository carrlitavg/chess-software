package software.ulpgc.chess.user.architecture.ports;

import software.ulpgc.chess.user.architecture.model.User;

import java.util.List;

public interface UserStore {
    void save(User user);
    User load(String id);
    List<User> loadAll();
    void delete(String id);
}
