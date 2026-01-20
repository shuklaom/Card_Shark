package main.java.com.cardshark.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import main.java.com.cardshark.inventory.playerdeck.PlayerDeck;
import main.java.com.cardshark.user.User;

public interface PlayerDeckRepository extends CrudRepository<PlayerDeck, Long> {

	@Query("SELECT D FROM PlayerDeck D WHERE D.user = ?1 and D.playerDeckId = ?2")
	Optional<PlayerDeck> findByUser(User user, byte playerDeckId);
}
