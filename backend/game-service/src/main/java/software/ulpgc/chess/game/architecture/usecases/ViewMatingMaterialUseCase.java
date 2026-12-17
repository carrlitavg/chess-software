package software.ulpgc.chess.game.architecture.usecases;

import software.ulpgc.chess.game.architecture.domain.MatingMaterial;
import software.ulpgc.chess.game.architecture.model.Color;
import software.ulpgc.chess.game.architecture.ports.GameStore;

public class ViewMatingMaterialUseCase {
    private final GameStore store;
    private final MatingMaterial material = new MatingMaterial();

    public ViewMatingMaterialUseCase(GameStore store) {
        this.store = store;
    }

    public boolean execute(String id, Color color) {
        return material.isSufficient(store.load(id).position().board(), color);
    }
}
