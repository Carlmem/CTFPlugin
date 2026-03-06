package org.carlmem.ctf.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.registrar.ReloadableRegistrarEvent;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.carlmem.ctf.service.team.TeamService;
import org.carlmem.ctf.util.CommandsUtil;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class CTFScoreCommand implements CommandFactory {

    private final TeamService teamService;

    @Override
    public LiteralArgumentBuilder<CommandSourceStack> create(ReloadableRegistrarEvent<@NotNull Commands> commands) {
        return Commands.literal("score")
                .requires(this::isPlayer)
                .executes(commandContext -> {
                    final var player = (Player) commandContext.getSource().getSender();
                    this.teamService.getAll().forEach(team -> {
                        player.sendMessage(team.getType().name() + ": " + team.getScore());
                    });

                    return com.mojang.brigadier.Command.SINGLE_SUCCESS;
                });
    }
}
