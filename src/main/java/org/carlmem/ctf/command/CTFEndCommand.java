package org.carlmem.ctf.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.registrar.ReloadableRegistrarEvent;
import lombok.RequiredArgsConstructor;
import org.carlmem.ctf.model.Game;
import org.carlmem.ctf.model.GameEndType;
import org.carlmem.ctf.service.game.GameEndService;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class CTFEndCommand implements CommandFactory {

    private final Game game;

    private final GameEndService gameEndService;

    @Override
    public LiteralArgumentBuilder<CommandSourceStack> create(ReloadableRegistrarEvent<@NotNull Commands> commands) {
        return Commands.literal("stop")
                .requires(this::isAdmin)
                .executes(commandContext -> {
                    if (!this.game.isStarted()) {
                        commandContext.getSource().getSender().sendMessage("Game is already stopped");
                        return 0;
                    }

                    this.gameEndService.end(GameEndType.API);
                    return com.mojang.brigadier.Command.SINGLE_SUCCESS;
                });
    }
}
