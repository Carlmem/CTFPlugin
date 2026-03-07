package org.carlmem.ctf.service.game;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Bukkit;
import org.carlmem.ctf.scheduler.Timer;
import org.carlmem.ctf.model.Game;
import org.carlmem.ctf.service.broadcast.BroadcastService;
import org.carlmem.ctf.service.game.requirement.GameStartRequirement;

import java.util.List;

@RequiredArgsConstructor
public class GameStartServiceImpl implements GameStartService {

    private final Game game;

    private final Timer timer;

    private final BossBar gameBar;

    private final BroadcastService broadcastService;

    private final List<GameStartRequirement> gameStartRequirements;

    @Override
    public void start() {
        if (this.game.isStarted()) {
            return;
        }

        boolean requirementsMet = this.gameStartRequirements.stream().allMatch(GameStartRequirement::met);
        if (!requirementsMet) {
            return;
        }

        this.game.setStarted(true);
        this.timer.start();
        Bukkit.getOnlinePlayers().forEach(this.gameBar::addViewer);
        this.broadcastService.broadcast(Component.text("Game started", NamedTextColor.GREEN));
    }
}
