package org.carlmem.ctf.listener;

import lombok.RequiredArgsConstructor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerQuitEvent;
import org.carlmem.ctf.service.team.flag.FlagCarrierDropService;

@RequiredArgsConstructor
public class PlayerLeaveListener implements Listener {

    private final FlagCarrierDropService flagCarrierDropService;

    @EventHandler
    public void onPlayerLeave(PlayerQuitEvent event) {
        this.flagCarrierDropService.dropAtPlayerLocation(event.getPlayer().getUniqueId());
    }
}
