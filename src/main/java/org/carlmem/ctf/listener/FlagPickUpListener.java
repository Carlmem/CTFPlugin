package org.carlmem.ctf.listener;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.carlmem.ctf.model.Game;
import org.carlmem.ctf.service.team.flag.FlagService;

@RequiredArgsConstructor
public class FlagPickUpListener implements Listener {

    private final Game game;

    private final FlagService flagService;

    @EventHandler
    public void onRightClick(PlayerInteractEvent event) {
        if (!this.game.isStarted()) {
            return;
        }

        final var player = event.getPlayer();
        if (event.getHand() != EquipmentSlot.HAND) {
            return;
        }

        if (event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }

        this.flagService.pickup(player, event.getClickedBlock());
    }

}
