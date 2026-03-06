package org.carlmem.ctf.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.registrar.ReloadableRegistrarEvent;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface CommandFactory {

    LiteralArgumentBuilder<CommandSourceStack> create(ReloadableRegistrarEvent<@NotNull Commands> event);

    default boolean isPlayer(CommandSourceStack commandSourceStack) {
        final var sender = commandSourceStack.getSender();
        return sender instanceof Player;
    }

    default boolean isAdmin(CommandSourceStack commandSourceStack) {
        final var sender = commandSourceStack.getSender();
        if (!isPlayer(commandSourceStack)) {
            return false;
        }

        final var player = (Player) sender;
        return player.isOp() || player.hasPermission("ctf.admin");
    }
}
