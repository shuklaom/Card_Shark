package com.cardshark.model.lobby;

import com.cardshark.model.user.User;

import java.util.ArrayList;

public class Lobby {
    private int lobbyID;
    private User host;
    private ArrayList<User> players;

    public Lobby(User host) {
        this.lobbyID = 0;
        this.host = host;
        this.players = new ArrayList<>();
        players.add(host);
    }

    public int getLobbyID() {
        return this.lobbyID;
    }

    public void setLobbyID(int lobbyID) {
        this.lobbyID = lobbyID;
    }

    public User getHost() {
        return this.host;
    }

    public void setHost(User newHost) {
        this.host = newHost;
    }

    public void addPlayer(User user) {
        this.players.add(user);
    }

    public void removePlayer(User user) {
        this.players.remove(user);
    }

    public ArrayList<User> getPlayers() {
        return this.players;
    }
}
