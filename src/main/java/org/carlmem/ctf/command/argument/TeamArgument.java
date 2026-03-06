package org.carlmem.ctf.command.argument;

import com.mojang.brigadier.StringReader;
import com.mojang.brigadier.arguments.ArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.DynamicCommandExceptionType;
import com.mojang.brigadier.suggestion.Suggestions;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import io.papermc.paper.command.brigadier.MessageComponentSerializer;
import io.papermc.paper.command.brigadier.argument.CustomArgumentType;
import net.kyori.adventure.text.Component;
import org.carlmem.ctf.model.TeamType;
import org.jspecify.annotations.NullMarked;

import java.util.Locale;
import java.util.concurrent.CompletableFuture;

@NullMarked
public class TeamArgument implements CustomArgumentType.Converted<TeamType, String> {

    private static final DynamicCommandExceptionType ERROR_INVALID_TEAM = new DynamicCommandExceptionType(team -> {
        return MessageComponentSerializer.message().serialize(Component.text(team + " is not an existed team."));
    });

    @Override
    public TeamType convert(String nativeType) throws CommandSyntaxException {
        try {
            return TeamType.valueOf(nativeType.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException e) {
            throw ERROR_INVALID_TEAM.create(nativeType);
        }
    }

    @Override
    public <S> CompletableFuture<Suggestions> listSuggestions(CommandContext<S> context, SuggestionsBuilder builder) {
        for (TeamType teamType : TeamType.values()) {
            final var teamName = teamType.toString();

            if (teamName.startsWith(builder.getRemainingLowerCase())) {
                builder.suggest(teamType.toString());
            }
        }

        return builder.buildFuture();
    }

    @Override
    public ArgumentType<String> getNativeType() {
        return StringArgumentType.word();
    }
}
