package main.java.com.cardshark.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import io.swagger.annotations.ApiResponse;
import io.swagger.annotations.ApiResponses;
import main.java.com.cardshark.inventory.card.Card;
import main.java.com.cardshark.inventory.card.CardName;
import main.java.com.cardshark.repository.CardRepository;

/**
 * @author Om Shukla
 * 
 *         THIS CLASS WILL NEVER BE USED BY FRONTEND
 */
@Api(value = "CardController", description = "Controller for adding and updating any new/existing cards in the game while the server is running.")
@Controller
@RequestMapping(path = "/card")
public class CardController {
	@Autowired
	private CardRepository cardRepository;

	/**
	 * This method should never be used by the user or the front end, the purpose of
	 * this method is for the backend to add cards that the players can use.
	 * 
	 * @param cardName
	 * @param decription
	 * @param effect
	 * @return
	 */
	@ApiOperation(value = "Create a new card that players are able to collect.", response = String.class, tags = "addNewCard")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@PostMapping(path = "/add")
	public @ResponseBody String addNewCard(@RequestParam CardName cardName) {
		if (cardRepository.findByCardName(cardName).isEmpty()) {
			Card newCard = new Card(cardName);
			cardRepository.save(newCard);
			return "Card Saved";
		}
		return "Card Already Exists";
	}

	/**
	 * This method is for adding any new card that is created.
	 * 
	 * @return Saved / already exists
	 */
	@ApiOperation(value = "Add all cards from the cardName class to the database.", response = String.class, tags = "addAllCards")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@PostMapping(path = "/add/all")
	public @ResponseBody String addAllCards() {
		Card card;
		String returnString = "";
		CardName cardNames[] = CardName.values();
		for (CardName cardName : cardNames) {
			if (cardRepository.findByCardName(cardName).isEmpty()) {
				card = new Card(cardName);
				cardRepository.save(card);
				returnString += "Saved " + cardName.toString() + " \n";
			}

		}
		return returnString;
	}

	/**
	 * Updates all values that have been modified since the last save.
	 * 
	 * @return A string of all IDs that have been updated.
	 */
	@ApiOperation(value = "Update all cards to any new values from the cardName class and also add any new cards to the database", response = String.class, tags = "updateAllCards")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@PutMapping(path = "/update/all")
	public @ResponseBody String updateAllCards() {
		Optional<Card> card;
		Card newCard;
		String returnString = addAllCards();
		;
		CardName cardNames[] = CardName.values();
		for (CardName cardName : cardNames) {
			card = cardRepository.findById(cardName.getId());
			if (card.isPresent()) {
				newCard = card.get();
				if (cardName.getHp() != newCard.getHp()) {
					updateHp(cardName.getId(), cardName.getHp());
					returnString += "Updated Hp of card " + cardName.getId() + "\n";
				}
				if (cardName.getDefence() != newCard.getDefence()) {
					updateDefence(cardName.getId(), cardName.getDefence());
					returnString += "Updated Defence of card " + cardName.getId() + "\n";
				}
				if (cardName.getAttack() != newCard.getAttack()) {
					updateAttack(cardName.getId(), cardName.getAttack());
					returnString += "Updated Attack of card " + cardName.getId() + "\n";
				}
				if (cardName.getGroup() != newCard.getCardType()) {
					cardRepository.updateCardType(cardName.getId(), cardName.getGroup());
					returnString += "Updated Card Type of card " + cardName.getId() + "\n";
				}
				if (cardName.getDecription() != newCard.getDecription()) {
					updateDecription(cardName.getId(), cardName.getDecription());
					returnString += "Updated Decription of card " + cardName.getId() + "\n";
				}
			}
		}
		return returnString;
	}

	/**
	 * Update the hp value of the card that is passed in by the id.
	 * 
	 * @param id
	 * @param hp
	 * @return
	 */
	@ApiOperation(value = "Update the hp stat of a card.", response = String.class, tags = "updateHp")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@PutMapping(path = "/update/hp/{id}")
	public @ResponseBody String updateHp(@PathVariable int id, @RequestParam double hp) {
		cardRepository.updateHp(id, hp);
		return "Updated Card HP";
	}

	/**
	 * Update the Defence value of the card that is passed in by the id.
	 * 
	 * @param id
	 * @param defence
	 * @return
	 */
	@ApiOperation(value = "Update the defence stat of a card.", response = String.class, tags = "updateDefence")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@PutMapping(path = "/update/defence/{id}")
	public @ResponseBody String updateDefence(@PathVariable int id, @RequestParam double defence) {
		cardRepository.updateDefence(id, defence);
		return "Updated Card Defence";
	}

	/**
	 * Update the Attack Value of the card that is passed in by the id.
	 * 
	 * @param id
	 * @param attack
	 * @return
	 */
	@ApiOperation(value = "Update the attack stat of a card.", response = String.class, tags = "updateAttack")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@PutMapping(path = "/update/attack/{id}")
	public @ResponseBody String updateAttack(@PathVariable int id, @RequestParam double attack) {
		cardRepository.updateAttack(id, attack);
		return "Updated Card Attack";
	}

	/**
	 * 
	 * @param id
	 * @param decription
	 * @return
	 */
	@ApiOperation(value = "Update the decription of a card.", response = String.class, tags = "updateDecription")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@PutMapping(path = "/update/decription/{id}")
	public @ResponseBody String updateDecription(@PathVariable int id, @RequestParam String decription) {
		cardRepository.updateDecription(id, decription);
		return "Updated Decription";
	}

	/**
	 * @return all Cards
	 */
	@ApiOperation(value = "Gets a list of all cards in the database.", response = Iterable.class, tags = "getAllCards")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@GetMapping(path = "/all")
	public @ResponseBody Iterable<Card> getAllCards() {
		return cardRepository.findAll();
	}

	/**
	 * @param id
	 * @return Success/Failure Delete card by card id.
	 */
	@ApiOperation(value = "Delete a card with the given id.", response = String.class, tags = "deleteCardId")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@DeleteMapping(path = "/deleteById/{id}")
	public @ResponseBody String deleteCardId(@PathVariable int id) {
		Optional<Card> card = cardRepository.findById(id);
		if (card.isPresent()) {
			cardRepository.delete(card.get());
			return "Success";
		}
		return "Failure";
	}

	/**
	 * 
	 * @return confirmation message
	 */
	@ApiOperation(value = "Delete All Cards in the database", response = String.class, tags = "deleteAllCards")
	@ApiResponses(value = { @ApiResponse(code = 200, message = "Success | OK"),
			@ApiResponse(code = 401, message = "Not Authorized!"), @ApiResponse(code = 403, message = "Forbidden!"),
			@ApiResponse(code = 404, message = "Not Found!") })
	@DeleteMapping(path = "/delete/all")
	public @ResponseBody String deleteAllCards() {
		cardRepository.deleteAll();
		return "Deleted all Cards!";
	}
}
