package org.carlmem.ctf.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.registrar.ReloadableRegistrarEvent;
import lombok.RequiredArgsConstructor;
import org.carlmem.ctf.model.Game;
import org.carlmem.ctf.service.game.GameStartService;
import org.carlmem.ctf.util.CommandsUtil;
import org.jetbrains.annotations.NotNull;

@RequiredArgsConstructor
public class CTFStartCommand implements CommandFactory {

    private final Game game;

    private final GameStartService gameStartService;

    @Override
    public LiteralArgumentBuilder<CommandSourceStack> create(ReloadableRegistrarEvent<@NotNull Commands> commands) {
        return Commands.literal("start")
                .requires(this::isAdmin)
                .executes(commandContext -> {
                    if (this.game.isStarted()) {
                        return 0;
                    }

                    this.gameStartService.start();
                    return com.mojang.brigadier.Command.SINGLE_SUCCESS;
                });
    }
}
