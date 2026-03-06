package org.carlmem.ctf.service;

import lombok.RequiredArgsConstructor;
import org.bukkit.attribute.Attribute;
import org.bukkit.entity.Player;
import org.carlmem.ctf.repository.PlayerTeamRepository;
import org.carlmem.ctf.service.team.flag.FlagCarrierDropService;

@RequiredArgsConstructor
public class PlayerDeathServiceImpl implements PlayerDeathService {

    private final PlayerTeamRepository playerTeamRepository;

    private final FlagCarrierDropService flagCarrierDropService;

    @Override
    public void death(Player player) {
        final var playerId = player.getUniqueId();

        this.flagCarrierDropService.dropAtPlayerLocation(playerId);

        final var team = this.playerTeamRepository.getTeamByPlayerId(playerId);
        player.teleport(team.getFlag().getSpawnLocation());
        player.setHealth(player.getAttribute(Attribute.MAX_HEALTH).getBaseValue());
    }
}
