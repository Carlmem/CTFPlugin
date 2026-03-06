package org.carlmem.ctf.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.bukkit.Location;
import org.bukkit.Material;

@Setter
@Getter
@RequiredArgsConstructor
public class Flag {

    private final Material material;

    private Location spawnLocation;

    private Location blockFlagCurrentLocation;
}
