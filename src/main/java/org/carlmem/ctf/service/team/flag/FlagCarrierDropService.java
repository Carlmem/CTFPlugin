package org.carlmem.ctf.service.team.flag;

import org.bukkit.Location;

import java.util.UUID;

public interface FlagCarrierDropService {

    void dropAtPlayerLocation(UUID playerId);
}
