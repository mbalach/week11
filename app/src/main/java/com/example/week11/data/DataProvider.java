package com.example.week11.data;

import com.example.week11.model.Match;
import com.example.week11.model.Player;
import com.example.week11.model.Team;

import java.util.ArrayList;
import java.util.List;

public class DataProvider {

    public List<Team> createSampleTeams() {
        List<Team> teams = new ArrayList<>();
        teams.add(new Team("T01","FC Barcelona", "Spain", "La Liga"));
        teams.add(new Team("T02","Manchester United", "England", "Premier League"));
        teams.add(new Team("T03","Bayern Munich", "Germany", "Bundesliga"));
        teams.add(new Team("T04","Juventus", "Italy", "Serie A"));
        teams.add(new Team("T05","Paris Saint-Germain", "France", "Ligue 1"));
        return teams;
    }

    public List<Player> createSamplePlayers() {
        List<Player> players = new ArrayList<>();
        players.add(new Player("P01","Lionel Messi", "Forward", "FC Barcelona"));
        players.add(new Player("P02","Cristiano Ronaldo", "Forward", "Juventus"));
        players.add(new Player("P03","Robert Lewandowski", "Forward", "Bayern Munich"));
        players.add(new Player("P04","Kylian Mbappé", "Forward", "Paris Saint-Germain"));
        return players;
    }

    public List<Match> createSampleMatches() {
        List<Match> matches = new ArrayList<>();
        matches.add(new Match("M01","FCB vs RM","FC Barcelona", "Real Madrid", "2-1"));
        matches.add(new Match("M01","MU vs LIV","Manchester United", "Liverpool", "0-3"));
        matches.add(new Match("M01","BM vs BD","Bayern Munich", "Borussia Dortmund", "4-2"));
        return matches;
    }


}
