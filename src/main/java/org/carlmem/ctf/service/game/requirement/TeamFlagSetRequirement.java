package org.carlmem.ctf.service.game.requirement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.kyori.adventure.text.Component;
import org.carlmem.ctf.service.broadcast.BroadcastService;
import org.carlmem.ctf.service.team.TeamService;

@Slf4j
@RequiredArgsConstructor
public class TeamFlagSetRequirement implements GameStartRequirement {

    private final TeamService teamService;

    private final BroadcastService broadcastService;

    @Override
    public boolean met() {
        return this.teamService.getAll().stream().allMatch(
                team -> {
                    boolean setFlag = team.getFlag().getBlockFlagCurrentLocation() != null;
                    if (!setFlag) {
                        log.warn("flag for team: {}, wasn't set", team.getType());
                        this.broadcastService.broadcast(Component.text("flag for team: " + team.getType() + " wasn't set"));
                    }

                    return setFlag;
                }
        );
    }
}
