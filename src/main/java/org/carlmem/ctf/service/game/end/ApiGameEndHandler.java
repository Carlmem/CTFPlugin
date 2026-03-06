package org.carlmem.ctf.service.game.end;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.carlmem.ctf.model.GameEndType;
import org.carlmem.ctf.service.broadcast.BroadcastService;

@RequiredArgsConstructor
public class ApiGameEndHandler implements GameEndHandler {

    private final BroadcastService broadcastService;

    @Override
    public void handle() {
        this.broadcastService.broadcast(Component.text("Admin has stopped the game"));
    }

    @Override
    public GameEndType getType() {
        return GameEndType.API;
    }
}
