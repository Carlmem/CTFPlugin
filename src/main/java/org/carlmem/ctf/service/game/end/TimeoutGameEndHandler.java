package org.carlmem.ctf.service.game.end;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.carlmem.ctf.model.GameEndType;
import org.carlmem.ctf.service.broadcast.BroadcastService;

@RequiredArgsConstructor
public class TimeoutGameEndHandler implements GameEndHandler {

    private final BroadcastService broadcastService;

    @Override
    public void handle() {
        this.broadcastService.broadcast(Component.text("Nobody has won due to timeout"));
    }

    @Override
    public GameEndType getType() {
        return GameEndType.TIMEOUT;
    }
}
