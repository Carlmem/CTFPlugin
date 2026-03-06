package org.carlmem.ctf.service.game.reset;

import lombok.RequiredArgsConstructor;
import org.bukkit.Material;
import org.carlmem.ctf.service.team.PlayerTeamService;
import org.carlmem.ctf.service.team.TeamService;

@RequiredArgsConstructor
public class TeamGameResetPart implements GameResetPart {

    private final TeamService teamService;

    private final PlayerTeamService playerTeamService;

    @Override
    public void reset() {
        this.teamService.getAll().forEach(team -> {
            team.setScore(0);

            final var flag = team.getFlag();
            final var flagLoc = flag.getBlockFlagCurrentLocation();
            if (flagLoc != null) {
                flagLoc.getBlock().setType(Material.AIR);
            }

            flag.setBlockFlagCurrentLocation(null);
            flag.setSpawnLocation(null);
        });

        this.playerTeamService.removeAllPlayers();
    }
}
