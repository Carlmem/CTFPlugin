package org.carlmem.ctf.repository;

import org.carlmem.ctf.model.Team;

import java.util.Optional;
import java.util.UUID;

public interface PlayerTeamRepository {

    Team getTeamByPlayerId(UUID playerId);

    void add(UUID playerId, Team team);

    void remove(UUID playerId);

    void removeAllPlayers();
}
