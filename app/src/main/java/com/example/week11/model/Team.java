package com.example.week11.model;

public class Team implements SoccerEntity {

    private String id;
    private String name;
    private String country;
    private String league;

    public Team(String id, String name, String country, String league) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.league = league;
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
    public String getLeague() { return this.league; }
    public String getCountry() { return country; }
}
