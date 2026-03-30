package com.example.week11.model;

public class Player implements SoccerEntity {

    private String id;
    private String name;
    private String position;
    private String team;

    public Player(String id, String name, String position, String team) {
        this.id = id;
        this.name = name;
        this.position = position;
        this.team = team;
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
    public String getTeam() { return this.team; }
    public String getPosition() { return position; }

}
