package org.carlmem.ctf.service.game.end;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import org.carlmem.ctf.model.GameEndType;
import org.carlmem.ctf.model.ScoreModel;
import org.carlmem.ctf.service.broadcast.BroadcastService;
import org.carlmem.ctf.service.team.TeamService;

@RequiredArgsConstructor
public class WinGameEndHandler implements GameEndHandler {

    private final ScoreModel scoreModel;

    private final TeamService teamService;

    private final BroadcastService broadcastService;

    @Override
    public void handle() {
        for (final var team : this.teamService.getAll()) {
            if (team.getScore() == this.scoreModel.maxScore()) {
                this.broadcastService.broadcast(Component.text(team.getType().name().toLowerCase() + " has won the game!"));
                break;
            }
        }

    }

    @Override
    public GameEndType getType() {
        return GameEndType.WIN;
    }
}
