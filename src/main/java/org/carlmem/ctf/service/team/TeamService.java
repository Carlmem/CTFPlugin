package org.carlmem.ctf.service.team;

import org.carlmem.ctf.model.Team;
import org.carlmem.ctf.model.TeamType;

import java.util.Collection;
import java.util.Collections;

public interface TeamService {

    /**
     *
     * @param type type of the team
     * @return team
     * @throws org.carlmem.ctf.exception.TeamNotFoundException if cannot find a team
     */
    Team getTeamByType(TeamType type);

    void addTeam(Team team);

    void increaseScore(Team team);

    Collection<Team> getAll();
}
