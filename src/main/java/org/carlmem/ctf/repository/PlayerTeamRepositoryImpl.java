package org.carlmem.ctf.repository;

import org.bukkit.Bukkit;
import org.carlmem.ctf.model.Team;

import java.util.*;


public class PlayerTeamRepositoryImpl implements PlayerTeamRepository {

    private final Map<UUID, Team> playerTeams = new HashMap<>();

    @Override
    public Team getTeamByPlayerId(UUID playerId) {
        return this.playerTeams.get(playerId);
    }

    @Override
    public void add(UUID playerId, Team team) {
        Optional.ofNullable(Bukkit.getPlayer(playerId))
                .ifPresent(player -> team.getScoreBoardTeam().addPlayer(player));

        this.playerTeams.put(playerId, team);
    }

    @Override
    public void remove(UUID playerId) {
        final var team = this.getTeamByPlayerId(playerId);
        if (team == null) {
            return;
        }

        Optional.ofNullable(Bukkit.getPlayer(playerId))
                        .ifPresent(player -> team.getScoreBoardTeam().removePlayer(player));

        this.playerTeams.remove(playerId);
    }

    @Override
    public void removeAllPlayers() {
        for (var playerId : new ArrayList<>(this.playerTeams.keySet())) {
            this.remove(playerId);
        }
    }
}
