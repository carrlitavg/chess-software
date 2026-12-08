package software.ulpgc.chess.user.architecture.usecases;

import software.ulpgc.chess.user.architecture.ports.PlayerClient;

public class FakePlayerClient implements PlayerClient {
    @Override
    public String create(String name) {
        return "player1";
    }
}
