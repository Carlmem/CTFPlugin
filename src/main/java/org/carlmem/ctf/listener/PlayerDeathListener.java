package org.carlmem.ctf.listener;

import lombok.RequiredArgsConstructor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.carlmem.ctf.event.CustomPlayerDeathEvent;
import org.carlmem.ctf.service.PlayerDeathService;

@RequiredArgsConstructor
public class PlayerDeathListener implements Listener {

    private final PlayerDeathService playerDeathService;

    @EventHandler
    public void onPlayerDeath(CustomPlayerDeathEvent event) {
        this.playerDeathService.death(event.getPlayer());
    }
}
