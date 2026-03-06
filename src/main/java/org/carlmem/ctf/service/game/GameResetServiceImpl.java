package org.carlmem.ctf.service.game;

import lombok.RequiredArgsConstructor;
import org.carlmem.ctf.service.game.reset.GameResetPart;

import java.util.List;

@RequiredArgsConstructor
public class GameResetServiceImpl implements GameResetService {

    private final List<GameResetPart> gameResetParts;

    @Override
    public void reset() {
        this.gameResetParts.forEach(GameResetPart::reset);
    }
}
