package org.carlmem.ctf.service.team.flag;

import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.carlmem.ctf.model.TeamType;

public interface FlagService {

    void set(Player player, TeamType teamType);

    void pickup(Player player, Block block);
}
