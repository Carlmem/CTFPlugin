package org.carlmem.ctf.repository;

import org.carlmem.ctf.model.Team;
import org.carlmem.ctf.model.TeamType;

import java.util.Collection;
import java.util.Optional;

public interface TeamRepository {

    Optional<Team> getByType(TeamType type);

    void add(Team team);

    void remove(TeamType teamType);

    Collection<Team> getAll();
}
