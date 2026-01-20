package main.java.com.cardshark.controller;

import java.util.HashSet;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import main.java.com.cardshark.inventory.card.Card;
import main.java.com.cardshark.inventory.playerdeck.PlayerDeck;
import main.java.com.cardshark.repository.CardRepository;
import main.java.com.cardshark.repository.PlayerDeckRepository;
import main.java.com.cardshark.repository.UserRepository;

/**
 * 
 */
@Api(value = "PlayerDeckController", description = "Controller for each player's deck and which cards each deck contains.")
@Controller
@RequestMapping(path = "/user/deck")
public class PlayerDeckController {

	/**
	 * 
	 */
	@Autowired
	private PlayerDeckRepository playerDeckRepository;

	/**
	 * 
	 */
	@Autowired
	private CardRepository cardRepository;

	/**
	 * 
	 */
	@Autowired
	private UserRepository userRepository;

	/**
	 * 
	 * @param userId
	 * @param playerDeckId
	 * @param cards
	 * @return
	 */
	@ApiOperation(value = "Create a new deck for a player with cards contained in it.", response = String.class, tags = "createDeck")
	@PostMapping(path = "/create/{userId}")
	public @ResponseBody String createDeck(@PathVariable UUID userId, @RequestParam int playerDeckId,
			@RequestParam int[] cards) {
		if (!userRepository.findById(userId).isEmpty()) {
			if (playerDeckRepository.findByUser(userRepository.findById(userId).get(), (byte) playerDeckId)
					.isPresent()) {
				return "Deck " + playerDeckId + " for userId " + userId + " already exists";
			}
			Set<Card> cardIds = new HashSet<>();
			Card foundCard;

			for (int cardId : cards) {
				if (cardRepository.findById(cardId).isPresent()) {
					foundCard = cardRepository.findById(cardId).get();
					cardIds.add(foundCard);
				}
			}

			PlayerDeck playerDeck = new PlayerDeck(findAvaliableId(), (byte) playerDeckId,
					userRepository.findById(userId).get(), cardIds);
			playerDeckRepository.save(playerDeck);

			return "Created deck with " + playerDeck.toString();
		} else {
			return "Invalid player Id";
		}

	}

	private long findAvaliableId() {
		long i = 0;
		while (true) {
			if (playerDeckRepository.findById(i).isEmpty()) {
				return i;
			} else {
				i++;
			}
		}
	}

	/**
	 * 
	 * @return
	 */
	@ApiOperation(value = "Get list of all player decks", response = Iterable.class, tags = "getPlayerDecks")
	@GetMapping(path = "/all")
	public @ResponseBody Iterable<PlayerDeck> getPlayerDecks() {
		return playerDeckRepository.findAll();
	}

	@GetMapping(path = "/allForUser/{id}")
	public @ResponseBody Optional<PlayerDeck> getPlayerDeckForUser(@PathVariable long id) {
		return playerDeckRepository.findById( id);
	}

	@PostMapping(path = "/add/{deckId}")
	public @ResponseBody String addCardToDeck(@PathVariable long deckId, @RequestParam int[] cards) {
		if (playerDeckRepository.findById(deckId).isPresent()) {
			PlayerDeck playerDeck = playerDeckRepository.findById(deckId).get();
			Set<Card> cardsInDeck = playerDeck.getCards();
			for (int card : cards) {
				cardsInDeck.add(cardRepository.findById(card).get());
			}
			playerDeckRepository.deleteById(deckId);
			playerDeckRepository.save(playerDeck);
			return "Success " + playerDeck.getDeckId();
		} else {
			return "Deck does not exist";
		}
	}
}
