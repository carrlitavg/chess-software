package software.ulpgc.chess.matches.architecture.usecases;

import software.ulpgc.chess.matches.architecture.ports.GameCreator;

public class FakeGameCreator implements GameCreator {
    @Override
    public String create() {
        return "game1";
    }
}
