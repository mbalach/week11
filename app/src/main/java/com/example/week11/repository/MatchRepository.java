package com.example.week11.repository;

import com.example.week11.model.Match;

import java.util.List;

public class MatchRepository extends Repository<Match>  {

    /**
     * Filters Matches by Teams
     *
     * @param team team to filter by
     * @return filtered list of matches*/
    public List<Match> filterByTeam(String team) {
        return filter(match -> match.getAwayTeam().equals(team) || match.getHomeTeam().equals(team)).getAllItems();
        // Since there are 2 types of teams so we need to check both of them for filtering.
    }

}
