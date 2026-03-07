package org.carlmem.ctf.service.team.flag;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.carlmem.ctf.exception.TeamNotFoundException;
import org.carlmem.ctf.model.Cube;
import org.carlmem.ctf.model.FlagCarrier;
import org.carlmem.ctf.model.Team;
import org.carlmem.ctf.model.TeamType;
import org.carlmem.ctf.repository.FlagCarrierRepository;
import org.carlmem.ctf.service.broadcast.BroadcastService;
import org.carlmem.ctf.service.team.PlayerTeamService;
import org.carlmem.ctf.service.team.TeamService;
import org.carlmem.ctf.util.FlagUtil;
import org.carlmem.ctf.util.LocationUtil;

@Slf4j
@RequiredArgsConstructor
public class FlagServiceImpl implements FlagService {

    private final TeamService teamService;

    private final BroadcastService broadcastService;

    private final PlayerTeamService playerTeamService;

    private final FlagCarrierRepository flagCarrierRepository;

    @Override
    public void set(Player player, TeamType teamType) {
        Team team;
        try {
            team = this.teamService.getTeamByType(teamType);
        } catch (TeamNotFoundException e) {
            player.sendMessage("Team not found " + teamType);
            log.warn(e.getMessage(), e);
            return;
        }

        final var flag = team.getFlag();
        final var flagLoc = flag.getBlockFlagCurrentLocation();
        if (flagLoc != null) {
            flagLoc.getBlock().setType(Material.AIR);
        }

        final var location = player.getLocation();
        flag.setSpawnLocation(location);
        flag.setBlockFlagCurrentLocation(location);

        final var flagX = location.getBlockX();
        final var flagY = location.getBlockY();
        final var flagZ = location.getBlockZ();

        team.setBaseCube(new Cube(location.getWorld(), flagX + 3, flagY + 3, flagZ + 3, flagX - 3, flagY, flagZ - 3));

        FlagUtil.createFlagBlock(flag.getMaterial(), location);
    }

    @Override
    public void pickup(Player player, Block block) {
        final var location = block.getLocation();
        final var team = this.playerTeamService.getTeamByPlayerId(player.getUniqueId());
        if (team == null) {
            return;
        }

        final var result = this.pickupTeamFlag(location, team);
        if (result) {
            return;
        }

        this.pickupEnemyFlag(player, location);
    }

    private boolean pickupTeamFlag(Location location, Team team) {
        final var flag = team.getFlag();
        final var spawnLoc = flag.getSpawnLocation();
        if (LocationUtil.isSame(spawnLoc, location)) {
            return true;
        }

        final var currentLoc = flag.getBlockFlagCurrentLocation();
        if (!LocationUtil.isSame(spawnLoc, currentLoc) && LocationUtil.isSame(location, currentLoc)) {
            currentLoc.getBlock().setType(Material.AIR);
            FlagUtil.createFlagBlock(flag.getMaterial(), spawnLoc);
            flag.setBlockFlagCurrentLocation(spawnLoc);
            this.broadcastService.broadcast(Component.text(team.getType() + " retrieved their flag"));
            return true;
        }

        return false;
    }

    private void pickupEnemyFlag(Player player, Location location) {
        final var team = this.getTeamByClickedFlag(location);
        if (team == null) {
            return;
        }

        final var enemyFlag = team.getFlag();
        enemyFlag.getBlockFlagCurrentLocation().getBlock().setType(Material.AIR);
        enemyFlag.setBlockFlagCurrentLocation(null);

        final var flagDisplay = FlagUtil.createFlagBlockDisplay(enemyFlag.getMaterial(), location);
        player.addPassenger(flagDisplay);

        this.flagCarrierRepository.add(player.getUniqueId(), new FlagCarrier(team.getType(), flagDisplay.getUniqueId()));

        this.broadcastService.broadcast(
                player.displayName()
                        .append(Component.space())
                        .append(Component.text("stole the flag of the team: " + team.getType()))
        );
    }

    private Team getTeamByClickedFlag(Location location) {
        for (final var team : this.teamService.getAll()) {
            final var flag = team.getFlag();
            if (LocationUtil.isSame(location, flag.getBlockFlagCurrentLocation())) {
                return team;
            }
        }

        return null;
    }

}
