package org.carlmem.ctf.service.team;

import org.carlmem.ctf.model.Team;
import org.carlmem.ctf.model.TeamType;

import javax.annotation.Nullable;
import java.util.UUID;

public interface PlayerTeamService {

    @Nullable
    Team getTeamByPlayerId(UUID playerId);

    /**
     *
     * @param playerId id of the player
     * @param teamType type of team
     * @throws org.carlmem.ctf.exception.TeamNotFoundException if team with teamType doesnt exist
     */
    void add(UUID playerId, TeamType teamType);

    void remove(UUID playerId);

    void leave(UUID playerId);

    void removeAllPlayers();
}
