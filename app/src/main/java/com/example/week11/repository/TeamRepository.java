package com.example.week11.repository;

import com.example.week11.model.Team;

import java.util.List;

public class TeamRepository extends Repository<Team> {

    /**
     * Filter the Team repository by leagues
     *
     * @param league league to filter by
     * @return filtered list*/
    public List<Team> filterByLeague(String league) {
        return filter(team -> team.getLeague().equals(league)).getAllItems();
    }

}
