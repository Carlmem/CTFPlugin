package org.carlmem.ctf.register;

import io.papermc.paper.command.brigadier.Commands;
import io.papermc.paper.plugin.lifecycle.event.types.LifecycleEvents;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.carlmem.ctf.command.*;
import org.carlmem.ctf.listener.*;
import org.carlmem.ctf.model.*;
import org.carlmem.ctf.repository.FlagCarrierRepositoryImpl;
import org.carlmem.ctf.repository.PlayerTeamRepositoryImpl;
import org.carlmem.ctf.repository.TeamRepositoryImpl;
import org.carlmem.ctf.scheduler.CarrierLocationScheduler;
import org.carlmem.ctf.scheduler.Timer;
import org.carlmem.ctf.service.BossBarUpdateServiceImpl;
import org.carlmem.ctf.service.PlayerDeathServiceImpl;
import org.carlmem.ctf.service.broadcast.BroadcastServiceImpl;
import org.carlmem.ctf.service.game.GameEndServiceImpl;
import org.carlmem.ctf.service.game.GameResetServiceImpl;
import org.carlmem.ctf.service.game.GameStartServiceImpl;
import org.carlmem.ctf.service.game.end.ApiGameEndHandler;
import org.carlmem.ctf.service.game.end.GameEndHandler;
import org.carlmem.ctf.service.game.end.TimeoutGameEndHandler;
import org.carlmem.ctf.service.game.end.WinGameEndHandler;
import org.carlmem.ctf.service.game.requirement.GameStartRequirement;
import org.carlmem.ctf.service.game.requirement.TeamFlagSetRequirement;
import org.carlmem.ctf.service.game.reset.BossBarGameResetPart;
import org.carlmem.ctf.service.game.reset.GameResetPart;
import org.carlmem.ctf.service.game.reset.TeamGameResetPart;
import org.carlmem.ctf.service.game.reset.TimerGameResetPart;
import org.carlmem.ctf.service.team.PlayerTeamServiceImpl;
import org.carlmem.ctf.service.team.TeamServiceImpl;
import org.carlmem.ctf.service.team.flag.FlagCarrierDropServiceImpl;
import org.carlmem.ctf.service.team.flag.FlagCarrierLocationServiceImpl;
import org.carlmem.ctf.service.team.flag.FlagServiceImpl;
import org.carlmem.ctf.util.CommandsUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@RequiredArgsConstructor
public class DependencyRegister {

    private final Plugin plugin;

    private final static int MAX_SCORE = 3;

    public void register() {
        final var flagCarrierRepository = new FlagCarrierRepositoryImpl();
        final var playerTeamRepository = new PlayerTeamRepositoryImpl();
        final var teamRepository = new TeamRepositoryImpl();

        teamRepository.add(
                Team.builder()
                        .scoreBoardTeam(createTeam("red"))
                        .type(TeamType.RED)
                        .flag(new Flag(Material.RED_CONCRETE))
                        .build()
        );

        teamRepository.add(
                Team.builder()
                        .scoreBoardTeam(createTeam("blue"))
                        .type(TeamType.BLUE)
                        .flag(new Flag(Material.BLUE_CONCRETE))
                        .build()
        );

        final var game = new Game();

        final var scoreModel = new ScoreModel(MAX_SCORE);

        final var bossBarTime = new BossBarTime();
        final var bossBar = BossBar.bossBar(Component.text(), 0, BossBar.Color.RED, BossBar.Overlay.PROGRESS);

        final var broadCastService = new BroadcastServiceImpl();
        final var teamService = new TeamServiceImpl(scoreModel, teamRepository);
        final var playerTeamService = new PlayerTeamServiceImpl(teamService, playerTeamRepository);

        final var flagService = new FlagServiceImpl(teamService, broadCastService, playerTeamService, flagCarrierRepository);
        final var flagCarrierLocationService = new FlagCarrierLocationServiceImpl(teamService, broadCastService, playerTeamService, flagCarrierRepository);
        final var flagCarrierDropService = new FlagCarrierDropServiceImpl(teamService, broadCastService, flagCarrierRepository);

        final var bossBarUpdateService = new BossBarUpdateServiceImpl(bossBar, teamService, bossBarTime);
        final var playerDeathService = new PlayerDeathServiceImpl(playerTeamRepository, flagCarrierDropService);

        final var timer = new Timer(this.plugin, bossBarTime);

        final var gameEndHandlers = Stream.of(
                new ApiGameEndHandler(broadCastService),
                new TimeoutGameEndHandler(broadCastService),
                new WinGameEndHandler(scoreModel, teamService, broadCastService)
        ).collect(Collectors.toMap(GameEndHandler::getType, Function.identity()));

        List<GameResetPart> gameResetParts = List.of(
                new TeamGameResetPart(teamService, playerTeamService),
                new TimerGameResetPart(timer),
                new BossBarGameResetPart(bossBar, bossBarTime)
        );

        final var gameResetService = new GameResetServiceImpl(gameResetParts);

        final var gameEndService = new GameEndServiceImpl(game, gameResetService, gameEndHandlers);

        final var gameRequirements = new ArrayList<GameStartRequirement>();
        gameRequirements.add(new TeamFlagSetRequirement(teamService));

        final var gameStartService = new GameStartServiceImpl(game, timer, bossBar, gameRequirements);

        final var carrierLocationScheduler = new CarrierLocationScheduler(this.plugin, flagCarrierLocationService);

        carrierLocationScheduler.start();

        this.commandsRegister(
                new CTFEndCommand(game, gameEndService),
                new CTFJoinCommand(game, playerTeamService),
                new CTFLeaveCommand(game, playerTeamService),
                new CTFScoreCommand(teamService),
                new CTFSetFlagCommand(game, flagService),
                new CTFStartCommand(game, gameStartService)
        );

        this.eventRegister(
                new FlagPickUpListener(game, flagService),
                new GameEndListener(gameEndService),
                new PlayerGetDamageListener(game),
                new PlayerDeathListener(playerDeathService),
                new PlayerLeaveListener(flagCarrierDropService),
                new UpdateBossBarListener(bossBarUpdateService)
        );
    }

    private void commandsRegister(CommandFactory... listeners) {
        final var command = Commands.literal(CommandsUtil.CTF_MAIN_COMMAND);
        this.plugin.getLifecycleManager().registerEventHandler(LifecycleEvents.COMMANDS, commands -> {
            for (final CommandFactory listener : listeners) {
                command.then(
                        listener.create(commands)
                );
            }

            commands.registrar().register(command.build());
        });
    }

    private void eventRegister(Listener... listeners) {
        final var manager = this.plugin.getServer().getPluginManager();
        for (final Listener listener : listeners) {
            manager.registerEvents(listener, plugin);
        }
    }

    private org.bukkit.scoreboard.Team createTeam(String name) {
        final var scoreboard = Bukkit.getScoreboardManager().getMainScoreboard();
        final var prevTeam = scoreboard.getTeam(name);
        if (prevTeam != null) {
            prevTeam.unregister();
        }

        org.bukkit.scoreboard.Team team = Bukkit.getScoreboardManager().getMainScoreboard()
                .registerNewTeam(name);
        team.setAllowFriendlyFire(false);
        return team;
    }

 }
