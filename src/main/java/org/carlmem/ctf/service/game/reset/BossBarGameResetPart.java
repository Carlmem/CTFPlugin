package org.carlmem.ctf.service.game.reset;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.carlmem.ctf.model.BossBarTime;
import org.carlmem.ctf.scheduler.Timer;

@RequiredArgsConstructor
public class BossBarGameResetPart implements GameResetPart {

    private final BossBar bossBar;

    private final BossBarTime bossBarTime;

    @Override
    public void reset() {
        this.bossBarTime.setTime(Timer.TEN_MINUTES);
        this.bossBar.name(Component.text(""));
    }
}
