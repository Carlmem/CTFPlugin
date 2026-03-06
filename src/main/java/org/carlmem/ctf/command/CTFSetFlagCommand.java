package org.carlmem.ctf.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.registrar.ReloadableRegistrarEvent;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.carlmem.ctf.command.argument.TeamArgument;
import org.carlmem.ctf.model.Game;
import org.carlmem.ctf.model.TeamType;
import org.carlmem.ctf.service.team.flag.FlagService;
import org.carlmem.ctf.util.CommandsUtil;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class CTFSetFlagCommand implements CommandFactory {

    private final Game game;

    private final FlagService flagService;

    @Override
    public LiteralArgumentBuilder<CommandSourceStack> create(ReloadableRegistrarEvent<@NotNull Commands> commands) {
        return Commands.literal("setflag")
                .requires(this::isAdmin)
                .then(Commands.argument("team", new TeamArgument())
                .executes(commandContext -> {
                    if (this.game.isStarted()) {
                        return 0;
                    }

                    final var player = (Player) commandContext.getSource().getSender();
                    final var teamType = commandContext.getArgument("team", TeamType.class);

                    this.flagService.set(player, teamType);
                    return com.mojang.brigadier.Command.SINGLE_SUCCESS;
                }));
    }
}
