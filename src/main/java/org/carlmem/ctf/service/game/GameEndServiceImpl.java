package org.carlmem.ctf.service.game;

import lombok.RequiredArgsConstructor;
import org.carlmem.ctf.model.Game;
import org.carlmem.ctf.model.GameEndType;
import org.carlmem.ctf.service.game.end.GameEndHandler;

import java.util.Map;
import java.util.Optional;

@RequiredArgsConstructor
public class GameEndServiceImpl implements GameEndService {

    private final Game game;

    private final GameResetService gameResetService;

    private final Map<GameEndType, GameEndHandler> gameEndHandlers;

    @Override
    public void end(GameEndType type) {
        Optional.ofNullable(this.gameEndHandlers.get(type))
                .ifPresent(GameEndHandler::handle);

        this.gameResetService.reset();
        this.game.setStarted(false);
    }
}
