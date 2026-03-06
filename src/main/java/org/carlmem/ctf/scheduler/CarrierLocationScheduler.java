package org.carlmem.ctf.scheduler;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.carlmem.ctf.service.team.flag.FlagCarrierLocationService;

@RequiredArgsConstructor
public class CarrierLocationScheduler {

    private final Plugin plugin;

    private final FlagCarrierLocationService flagCarrierLocationService;

    public void start() {
        Bukkit.getScheduler().runTaskTimer(this.plugin, this.flagCarrierLocationService::track, 0, 5);
    }
}
