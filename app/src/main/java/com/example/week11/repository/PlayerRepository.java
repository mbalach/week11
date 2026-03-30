package com.example.week11.repository;

import com.example.week11.model.Player;

import java.util.List;

public class PlayerRepository extends Repository<Player> {

    /**
     * Filters Players by Team
     *
     * @param team team to filter by
     * @return filtered list of players*/
    public List<Player> filterByTeam(String team) {
        return filter(player -> player.getTeam().equals(team)).getAllItems();
    }

}
