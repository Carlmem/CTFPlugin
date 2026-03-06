package org.carlmem.ctf.service.game.end;

import org.carlmem.ctf.model.GameEndType;

public interface GameEndHandler {

    void handle();

    GameEndType getType();
}
