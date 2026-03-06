package org.carlmem.ctf.service.game.requirement;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.carlmem.ctf.service.team.TeamService;

@Slf4j
@RequiredArgsConstructor
public class TeamFlagSetRequirement implements GameStartRequirement {

    private final TeamService teamService;

    @Override
    public boolean met() {
        return this.teamService.getAll().stream().allMatch(
                team -> {
                    boolean setFlag = team.getFlag().getBlockFlagCurrentLocation() != null;
                    if (!setFlag) {
                        log.warn("flag for team: {}, wasn't set", team.getType());
                    }

                    return setFlag;
                }
        );
    }
}
