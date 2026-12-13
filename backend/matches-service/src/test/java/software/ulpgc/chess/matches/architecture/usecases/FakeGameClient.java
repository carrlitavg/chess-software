package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.ports.GameClient;

public class FakeGameClient implements GameClient {
    private final String status;

    public FakeGameClient() {
        this("Playing");
    }

    public FakeGameClient(String status) {
        this.status = status;
    }

    @Override
    public String create() {
        return "game1";
    }

    @Override
    public String move(String gameId, String from, String to) {
        return status;
    }
}
