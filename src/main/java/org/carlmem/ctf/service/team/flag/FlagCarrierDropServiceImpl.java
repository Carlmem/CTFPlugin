package org.carlmem.ctf.service.team.flag;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.entity.Entity;
import org.carlmem.ctf.repository.FlagCarrierRepository;
import org.carlmem.ctf.service.broadcast.BroadcastService;
import org.carlmem.ctf.service.team.TeamService;
import org.carlmem.ctf.util.FlagUtil;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
public class FlagCarrierDropServiceImpl implements FlagCarrierDropService {

    private final TeamService teamService;

    private final BroadcastService broadcastService;

    private final FlagCarrierRepository flagCarrierRepository;

    @Override
    public void dropAtPlayerLocation(UUID playerId) {
        final var player = Bukkit.getPlayer(playerId);
        if (player == null) {
            return;
        }

        final var flagCarrier = this.flagCarrierRepository.getFlagCarrier(playerId);
        if (flagCarrier != null) {
            this.flagCarrierRepository.remove(playerId);
            final var enemyTeam = flagCarrier.teamType();
            final var team = this.teamService.getTeamByType(enemyTeam);
            final var flag = team.getFlag();
            final var playerLoc = player.getLocation();

            Optional.ofNullable(Bukkit.getEntity(flagCarrier.flagEntityId()))
                    .ifPresent(Entity::remove);

            FlagUtil.createFlagBlock(flag.getMaterial(), playerLoc);
            flag.setBlockFlagCurrentLocation(playerLoc);
            this.broadcastService.broadcast(
                    player.displayName()
                            .append(Component.text(" has dropped a team " + enemyTeam.name() + " flag"))
            );
        }
    }
}
