package org.carlmem.ctf.util;

import lombok.experimental.UtilityClass;
import org.bukkit.Location;

@UtilityClass
public class LocationUtil {

    public boolean isSame(Location loc1, Location loc2) {
        if (loc1 == null || loc2 == null) {
            return false;
        }

        return loc1.getWorld().getUID().equals(loc2.getWorld().getUID())
                && loc1.getBlockX() == loc2.getBlockX()
                && loc1.getBlockY() == loc2.getBlockY()
                && loc1.getBlockZ() == loc2.getBlockZ();
    }
}
