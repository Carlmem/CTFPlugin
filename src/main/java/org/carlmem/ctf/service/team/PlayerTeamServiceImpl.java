package org.carlmem.ctf.service.team;

import lombok.RequiredArgsConstructor;
import org.bukkit.Bukkit;
import org.carlmem.ctf.model.Team;
import org.carlmem.ctf.model.TeamType;
import org.carlmem.ctf.repository.PlayerTeamRepository;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;


@RequiredArgsConstructor
public class PlayerTeamServiceImpl implements PlayerTeamService {

    private final TeamService teamService;

    private final PlayerTeamRepository playerTeamRepository;

    @Override
    public @Nullable Team getTeamByPlayerId(UUID playerId) {
        return this.playerTeamRepository.getTeamByPlayerId(playerId);
    }

    @Override
    public void add(UUID playerId, TeamType teamType) {
        final var team = this.teamService.getTeamByType(teamType);
        this.playerTeamRepository.add(playerId, team);
        Optional.ofNullable(Bukkit.getPlayer(playerId))
                        .ifPresent(player -> player.sendMessage("you successfully joined the team: " + teamType));
    }

    @Override
    public void remove(UUID playerId) {
        this.playerTeamRepository.remove(playerId);
    }

    @Override
    public void leave(UUID playerId) {
        final var player = Bukkit.getPlayer(playerId);
        if (player == null) {
            return;
        }

        final var team = this.getTeamByPlayerId(playerId);
        if (team == null) {
            player.sendMessage("you are not in a team");
            return;
        }

        this.remove(playerId);
        player.sendMessage("you successfully left the team: " + team.getType());
    }

    @Override
    public void removeAllPlayers() {
        this.playerTeamRepository.removeAllPlayers();
    }
}
