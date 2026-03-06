package org.carlmem.ctf.model;


import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Getter
@Setter
@Builder
public class Team {

    private final TeamType type;

    private final Flag flag;

    private final org.bukkit.scoreboard.Team scoreBoardTeam;

    private Cube baseCube;

    private int score;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Team team = (Team) o;
        return type == team.type;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(type);
    }
}
