package org.carlmem.ctf.listener;

import lombok.RequiredArgsConstructor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.carlmem.ctf.event.UpdateBossBarEvent;
import org.carlmem.ctf.service.BossBarUpdateService;

@RequiredArgsConstructor
public class UpdateBossBarListener implements Listener {

    private final BossBarUpdateService bossBarUpdateService;

    @EventHandler
    public void onUpdateBossBar(UpdateBossBarEvent event) {
        this.bossBarUpdateService.updateBoosBar();
    }
}
