package software.ulpgc.chess.matches.infrastructure.adapters;

import software.ulpgc.chess.matches.architecture.usecases.CloseTimedOutMatchesUseCase;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class FlagFallWatcher {
    private final CloseTimedOutMatchesUseCase useCase;
    private final ScheduledExecutorService scheduler = Executors.newSingleThreadScheduledExecutor();

    public FlagFallWatcher(CloseTimedOutMatchesUseCase useCase) {
        this.useCase = useCase;
    }

    public void start() {
        scheduler.scheduleAtFixedRate(this::check, 1, 1, TimeUnit.SECONDS);
    }

    private void check() {
        try {
            useCase.execute();
        } catch (RuntimeException e) {
            System.err.println("Flag fall check failed: " + e.getMessage());
        }
    }
}
