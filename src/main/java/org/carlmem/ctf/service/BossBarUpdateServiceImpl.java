package org.carlmem.ctf.service;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.carlmem.ctf.model.BossBarTime;
import org.carlmem.ctf.model.Team;
import org.carlmem.ctf.service.team.TeamService;

@RequiredArgsConstructor
public class BossBarUpdateServiceImpl implements BossBarUpdateService {

    private final BossBar bossBar;

    private final TeamService teamService;

    private final BossBarTime bossBarTime;

    @Override
    public void updateBoosBar() {
        final var gameContext = Component.text();
        for (Team team : this.teamService.getAll()) {
            gameContext.append(
                    Component.text(
                            team.getType().name() + " score: " + team.getScore()
                    ).append(Component.space())
            );
        }

        final var time = this.bossBarTime.getTime();
        final var minutes = time / 60;
        final var seconds = time % 60;
        gameContext.append(Component.text("Timer: " + minutes + ":" + seconds));

        this.bossBar.name(
                gameContext.build()
        );
    }
}
