package org.carlmem.ctf;

import org.bukkit.plugin.java.JavaPlugin;
import org.carlmem.ctf.register.DependencyRegister;

public final class CTFPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        new DependencyRegister(this).register();
    }

    @Override
    public void onDisable() {

    }
}
