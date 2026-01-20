package main.java.com.cardshark.repository;

import org.springframework.data.repository.CrudRepository;

import main.java.com.cardshark.game.lobby.Lobby;

public interface LobbyRepository extends CrudRepository<Lobby, Integer>{

}
