package org.carlmem.ctf.listener;


import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.Cancellable;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.EntityDamageEvent;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.carlmem.ctf.event.CustomPlayerDeathEvent;
import org.carlmem.ctf.model.Game;

@RequiredArgsConstructor
public class PlayerGetDamageListener implements Listener {

    private final Game game;

    @EventHandler
    public void onAttack(EntityDamageByEntityEvent event) {
        if (!this.game.isStarted()) {
            event.setCancelled(true);
            return;
        }

        if (!(event.getDamager() instanceof Player)) {
            return;
        }

        if (!(event.getEntity() instanceof Player target)) {
            return;
        }

        onDeath(target, event.getFinalDamage(), event);
    }

    @EventHandler
    public void onDamage(EntityDamageEvent event) {
        if (!this.game.isStarted()) {
            event.setCancelled(true);
            return;
        }

        if (!(event.getEntity() instanceof Player target)) {
            return;
        }

        onDeath(target, event.getFinalDamage(), event);
    }

    private void onDeath(Player target, double finalDamage, Cancellable event) {
        final double remainingHealth = target.getHealth() - finalDamage;
        if (remainingHealth <= 0) {
            CustomPlayerDeathEvent.builder()
                    .player(target)
                    .build()
                    .callEvent();

            event.setCancelled(true);
        }
    }

}
