package org.carlmem.ctf.listener;

import lombok.RequiredArgsConstructor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.carlmem.ctf.event.GameStopEvent;
import org.carlmem.ctf.service.game.GameEndService;

@RequiredArgsConstructor
public class GameEndListener implements Listener {

    private final GameEndService gameEndService;

    @EventHandler
    public void onEnd(GameStopEvent event) {
        this.gameEndService.end(event.getGameEndType());
    }
}
