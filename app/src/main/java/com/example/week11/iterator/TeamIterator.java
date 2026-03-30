package com.example.week11.iterator;

import com.example.week11.model.Team;

import java.util.List;

public class TeamIterator implements CustomIterator<Team> {

    private final List<Team> teams;
    private int currentIndex;
    public TeamIterator(List<Team> teams) {
        this.teams = teams;
    }
    @Override
    public boolean hasNext() {
        return currentIndex < teams.size();
    }

    @Override
    public Team next() {
        return teams.get(currentIndex++);
    }

}
