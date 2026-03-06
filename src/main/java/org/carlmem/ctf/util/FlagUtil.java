package org.carlmem.ctf.util;

import lombok.experimental.UtilityClass;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.entity.BlockDisplay;
import org.bukkit.entity.Display;

@UtilityClass
public class FlagUtil {

    public Block createFlagBlock(Material material, Location location) {
        final var block = location.getBlock();
        block.setType(material);
        return block;
    }

    public BlockDisplay createFlagBlockDisplay(Material material, Location location) {
        return location.getWorld().spawn(location, BlockDisplay.class, blockDisplay -> {
            blockDisplay.setBlock(Bukkit.createBlockData(material));
            blockDisplay.setVisibleByDefault(true);
            blockDisplay.setBillboard(Display.Billboard.FIXED);
        });
    }
}
