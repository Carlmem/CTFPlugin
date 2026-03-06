package org.carlmem.ctf.service.game.reset;

import lombok.RequiredArgsConstructor;
import org.carlmem.ctf.scheduler.Timer;

@RequiredArgsConstructor
public class TimerGameResetPart implements GameResetPart {

    private final Timer timer;

    @Override
    public void reset() {
        this.timer.stop();
    }
}
