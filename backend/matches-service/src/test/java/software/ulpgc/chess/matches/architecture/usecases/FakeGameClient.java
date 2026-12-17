package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.ports.GameClient;

public class FakeGameClient implements GameClient {
    private final String status;
    private final boolean matingMaterial;

    public FakeGameClient() {
        this("Playing");
    }

    public FakeGameClient(String status) {
        this(status, true);
    }

    public FakeGameClient(String status, boolean matingMaterial) {
        this.status = status;
        this.matingMaterial = matingMaterial;
    }

    @Override
    public String create() {
        return "game1";
    }

    @Override
    public String view(String gameId) {
        return "{\"moves\":[],\"status\":\"" + status + "\"}";
    }

    @Override
    public String move(String gameId, String from, String to, String promotion) {
        return status;
    }

    @Override
    public boolean hasMatingMaterial(String gameId, String color) {
        return matingMaterial;
    }
}
