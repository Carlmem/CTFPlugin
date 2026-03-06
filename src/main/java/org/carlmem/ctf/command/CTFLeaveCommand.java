package org.carlmem.ctf.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.registrar.ReloadableRegistrarEvent;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.carlmem.ctf.model.Game;
import org.carlmem.ctf.service.team.PlayerTeamService;
import org.carlmem.ctf.util.CommandsUtil;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class CTFLeaveCommand implements CommandFactory {

    private final Game game;

    private final PlayerTeamService playerTeamService;

    @Override
    public LiteralArgumentBuilder<CommandSourceStack> create(ReloadableRegistrarEvent<@NotNull Commands> commands) {
        return Commands.literal("leave")
                .requires(this::isPlayer)
                .executes(commandContext -> {
                    final var player = (Player) commandContext.getSource().getSender();
                    if (this.game.isStarted()) {
                        player.sendMessage("you cannot leave team during the game");
                        return 0;
                    }

                    this.playerTeamService.leave(player.getUniqueId());
                    return com.mojang.brigadier.Command.SINGLE_SUCCESS;
                });
    }
}
