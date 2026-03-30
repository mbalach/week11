package com.example.week11.model;

public class Match implements SoccerEntity {

    private String id;
    private String name;
    private String homeTeam;
    private String awayTeam;
    private String score;

    public Match(String id, String name, String homeTeam, String awayTeam, String score) {
        this.id = id;
        this.name = name;
        this.homeTeam = homeTeam;
        this.awayTeam = awayTeam;
        this.score = score;
    }

    //Getters
    @Override
    public String getID() {
        return this.id;
    }
    @Override
    public String getName() {
        return this.name;
    }
    public String getHomeTeam() { return this.homeTeam; }
    public String getAwayTeam() { return this.awayTeam; }
    public String getScore() { return score; }
}
