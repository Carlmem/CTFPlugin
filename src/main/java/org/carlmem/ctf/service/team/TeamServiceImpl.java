package org.carlmem.ctf.service.team;

import lombok.RequiredArgsConstructor;
import org.carlmem.ctf.event.GameStopEvent;
import org.carlmem.ctf.event.UpdateBossBarEvent;
import org.carlmem.ctf.exception.TeamNotFoundException;
import org.carlmem.ctf.model.GameEndType;
import org.carlmem.ctf.model.ScoreModel;
import org.carlmem.ctf.model.Team;
import org.carlmem.ctf.model.TeamType;
import org.carlmem.ctf.repository.TeamRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
public class TeamServiceImpl implements TeamService {

    private final ScoreModel scoreModel;

    private final TeamRepository teamRepository;

    @Override
    public Team getTeamByType(TeamType type) {
        return this.teamRepository.getByType(type)
                .orElseThrow(() -> new TeamNotFoundException("cannot find team by type: " + type));
    }

    @Override
    public void addTeam(Team team) {
        this.teamRepository.add(team);
    }

    @Override
    public void increaseScore(Team team) {
        team.setScore(team.getScore() + 1);
        UpdateBossBarEvent.builder()
                .build()
                .callEvent();

        if (team.getScore() == this.scoreModel.maxScore()) {
            GameStopEvent.builder()
                    .gameEndType(GameEndType.WIN)
                    .build()
                    .callEvent();
        }
    }

    @Override
    public Collection<Team> getAll() {
        return new ArrayList<>(this.teamRepository.getAll());
    }
}
