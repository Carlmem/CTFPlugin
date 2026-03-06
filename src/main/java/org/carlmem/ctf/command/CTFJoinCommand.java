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
import org.carlmem.ctf.service.team.PlayerTeamService;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class CTFJoinCommand implements CommandFactory {

    private final Game game;

    private final PlayerTeamService playerTeamService;

    @Override
    public LiteralArgumentBuilder<CommandSourceStack> create(ReloadableRegistrarEvent<@NotNull Commands> commands) {
        return Commands.literal("join")
                .requires(this::isPlayer)
                .then(Commands.argument("team", new TeamArgument())
                .executes(commandContext -> {
                    final var player = (Player) commandContext.getSource().getSender();
                    if (this.game.isStarted()) {
                        player.sendMessage("you cannot join team during the game");
                        return 0;
                    }

                    final var teamType = commandContext.getArgument("team", TeamType.class);

                    this.playerTeamService.add(player.getUniqueId(), teamType);
                    return com.mojang.brigadier.Command.SINGLE_SUCCESS;
                }));
    }
}
