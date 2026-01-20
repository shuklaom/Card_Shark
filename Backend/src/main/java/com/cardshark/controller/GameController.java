package main.java.com.cardshark.controller;

import java.util.HashMap;
import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import io.swagger.annotations.Api;
import main.java.com.cardshark.game.CardInfo;
import main.java.com.cardshark.game.Game;
import main.java.com.cardshark.game.IdContainer;
import main.java.com.cardshark.inventory.card.Card;
import main.java.com.cardshark.repository.CardRepository;
import main.java.com.cardshark.repository.PlayerDeckRepository;
import main.java.com.cardshark.repository.UserRepository;

@Api(value = "PlayerDeckController", description = "Controller for Game.")
@Controller
@RequestMapping(path = "/game/{id1}/{id2}")
public class GameController
{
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

	@Autowired
	private UserRepository userRepository;

	HashMap<IdContainer, Game> games = new HashMap<>();

	@PostMapping(path = "/create")
	public @ResponseBody String createEmptyDeck(@PathVariable UUID id1, @PathVariable UUID id2)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			return "Game already exists.";
		}
		games.put(container,
				new Game(playerDeckRepository.findByUser(userRepository.findById(id1).get(), (byte) 1).get(),
						playerDeckRepository.findByUser(userRepository.findById(id2).get(), (byte) 1).get()));
		return "Game created.";
	}

	@GetMapping(path = "/get")
	public @ResponseBody Game getGame(@PathVariable UUID id1, @PathVariable UUID id2)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			return games.get(container);
		}
		return null;
	}

	@GetMapping(path = "/get/board")
	public @ResponseBody CardInfo[][] getGameBoard(@PathVariable UUID id1, @PathVariable UUID id2)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			return games.get(container).getBoard();
		}
		return null;
	}

	@GetMapping(path = "/get/turn")
	public @ResponseBody byte getGameTurn(@PathVariable UUID id1, @PathVariable UUID id2)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			return games.get(container).getTurn();
		}
		return -1;
	}

	@GetMapping(path = "/get/hand")
	public @ResponseBody List<Card> getGameHand(@PathVariable UUID id1, @PathVariable UUID id2)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			return games.get(container).getHand();
		}
		return null;
	}

	@GetMapping(path = "/get/turnOrder")
	public @ResponseBody int getGameTurnOrder(@PathVariable UUID id1, @PathVariable UUID id2)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			return games.get(container).getAvailableTurn();
		}
		return -1;
	}

	@GetMapping(path = "/get/update")
	public @ResponseBody boolean getGameIsDirty(@PathVariable UUID id1, @PathVariable UUID id2)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			Game game = games.get(container);
			boolean isDirty = game.getIsDirty();
			game.setIsDirty(false);
			return isDirty;
		}
		return false;
	}

	@GetMapping(path = "/get/endState")
	public @ResponseBody boolean getGameIsOver(@PathVariable UUID id1, @PathVariable UUID id2)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			return games.get(container).isFinished();
		}
		return true;
	}

	@PostMapping(path = "/move")
	public @ResponseBody String move(@PathVariable UUID id1, @PathVariable UUID id2, @RequestParam int moveIndex,
			@RequestParam int cardId, @RequestParam int row, @RequestParam int col, @RequestParam int intialRow,
			@RequestParam int intialCol)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			Game game = games.get(container);
			Card activeCard = cardRepository.findById(cardId).get();
			switch (moveIndex)
			{
			case 0:
				if (game.playCardToField(activeCard, row, col))
				{
					return "Card " + activeCard + " played to field.";
				}
				break;
			case 1:
				if (game.attack(activeCard, row, col, intialRow, intialCol))
				{
					return "Card " + activeCard + " attack at space " + moveIndex + ", " + moveIndex + ".";
				}
				break;
			case 2:
				if (game.changeMode(activeCard, row, col, intialRow, intialCol))
				{
					return "Card " + activeCard + " changed mode.";
				}
				break;
			case 3:
				if (game.directDamage(activeCard))
				{
					return "Hp of opponent decresed.";
				}
			}
			return "Move not allowed.";
		}
		return "Game isn't active.";
	}

	@DeleteMapping(path = "/end")
	public @ResponseBody String endGame(@PathVariable UUID id1, @PathVariable UUID id2)
	{
		IdContainer container = new IdContainer(id1, id2);
		if (games.containsKey(container))
		{
			games.remove(container);
			return "Game has ended.";
		}
		return "Game isn't active.";
	}
}
