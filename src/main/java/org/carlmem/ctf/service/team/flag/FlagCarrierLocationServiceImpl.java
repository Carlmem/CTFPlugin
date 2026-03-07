package org.carlmem.ctf.service.team.flag;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.carlmem.ctf.model.FlagCarrier;
import org.carlmem.ctf.model.Team;
import org.carlmem.ctf.repository.FlagCarrierRepository;
import org.carlmem.ctf.service.broadcast.BroadcastService;
import org.carlmem.ctf.service.team.PlayerTeamService;
import org.carlmem.ctf.service.team.TeamService;
import org.carlmem.ctf.util.FlagUtil;

import java.util.Optional;

@RequiredArgsConstructor
public class FlagCarrierLocationServiceImpl implements FlagCarrierLocationService {

    private final TeamService teamService;

    private final BroadcastService broadcastService;

    private final PlayerTeamService playerTeamService;

    private final FlagCarrierRepository flagCarrierRepository;

    @Override
    public void track() {
        this.flagCarrierRepository.getAll().forEach(entry -> {
            final var playerId = entry.getKey();
            final var flagCarrier = entry.getValue();
            final var player = Bukkit.getPlayer(playerId);
            if (player == null || !player.isOnline()) {
                this.flagCarrierRepository.remove(playerId);
                return;
            }

            final var team = this.playerTeamService.getTeamByPlayerId(playerId);
            Optional.ofNullable(team)
                    .map(Team::getBaseCube)
                    .filter(base -> base.contains(player.getLocation()))
                    .ifPresent(cube -> this.carrierOnBase(player, flagCarrier, team));
        });
    }

    private void carrierOnBase(Player player, FlagCarrier flagCarrier, Team team) {
        final var playerId = player.getUniqueId();
        this.flagCarrierRepository.remove(playerId);
        final var enemyTeamType = flagCarrier.teamType();
        final var enemyTeam = this.teamService.getTeamByType(enemyTeamType);
        final var enemyFlag = enemyTeam.getFlag();
        final var enemyFlagSpawnLocation = enemyFlag.getSpawnLocation();

        Optional.ofNullable(Bukkit.getEntity(flagCarrier.flagEntityId()))
                .ifPresent(Entity::remove);

        FlagUtil.createFlagBlock(enemyFlag.getMaterial(), enemyFlagSpawnLocation);
        enemyFlag.setBlockFlagCurrentLocation(enemyFlagSpawnLocation);
        this.broadcastService.broadcast(
                player.displayName()
                        .append(Component.text(" has successfully captured team " + enemyTeamType.name() + " flag"))
        );

        this.teamService.increaseScore(team);
    }
}
