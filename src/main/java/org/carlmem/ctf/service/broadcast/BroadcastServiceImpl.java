package org.carlmem.ctf.service.broadcast;

import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;

public class BroadcastServiceImpl implements BroadcastService {

    @Override
    public void broadcast(Component message) {
        Bukkit.broadcast(message);
    }
}
