package org.carlmem.ctf.scheduler;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.carlmem.ctf.event.GameStopEvent;
import org.carlmem.ctf.event.UpdateBossBarEvent;
import org.carlmem.ctf.model.BossBarTime;
import org.carlmem.ctf.model.GameEndType;

import java.util.Optional;

@RequiredArgsConstructor
public class Timer {

    private static final int BUKKIT_SECOND = 20;

    public static final int TEN_MINUTES = 600;

    private final Plugin plugin;

    private final BossBarTime bossBarTime;

    private BukkitTask timer;

    public void start() {
        this.stop();

        this.timer = Bukkit.getScheduler().runTaskTimer(
                this.plugin, new Runnable() {

                    int counter = TEN_MINUTES;

                    @Override
                    public void run() {
                        bossBarTime.setTime(this.counter--);
                        UpdateBossBarEvent.builder()
                                .build()
                                .callEvent();

                        if (this.counter == 0) {
                            stop();

                            GameStopEvent.builder()
                                    .gameEndType(GameEndType.TIMEOUT)
                                    .build()
                                    .callEvent();
                        }
                    }
                }, 0, BUKKIT_SECOND
        );
    }

    public void stop() {
        Optional.ofNullable(this.timer)
                .ifPresent(BukkitTask::cancel);
    }
}
