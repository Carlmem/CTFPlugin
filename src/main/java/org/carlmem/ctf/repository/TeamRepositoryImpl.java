package org.carlmem.ctf.repository;

import org.carlmem.ctf.model.Team;
import org.carlmem.ctf.model.TeamType;

import java.util.*;

public class TeamRepositoryImpl implements TeamRepository {

    private final Map<TeamType, Team> teams = new HashMap<>();

    @Override
    public Optional<Team> getByType(TeamType type) {
        return Optional.ofNullable(this.teams.get(type));
    }

    @Override
    public void add(Team team) {
        this.teams.put(team.getType(), team);
    }

    @Override
    public void remove(TeamType teamType) {
        this.teams.remove(teamType);
    }

    @Override
    public Collection<Team> getAll() {
        return new ArrayList<>(this.teams.values());
    }
}
