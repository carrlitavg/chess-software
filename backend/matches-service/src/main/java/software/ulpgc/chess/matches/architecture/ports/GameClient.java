package software.ulpgc.chess.matches.architecture.ports;

public interface GameClient {
    String create();
    String view(String gameId);
    String move(String gameId, String from, String to, String promotion);
    boolean hasMatingMaterial(String gameId, String color);
}
