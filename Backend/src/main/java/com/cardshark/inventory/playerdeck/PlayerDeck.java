package main.java.com.cardshark.inventory.playerdeck;

import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;

import io.swagger.annotations.ApiModelProperty;
import main.java.com.cardshark.inventory.card.Card;
import main.java.com.cardshark.user.User;

@Entity
public class PlayerDeck implements Comparable<Card> {

	@ApiModelProperty(notes = "Id of the deck internally", name = "id", required = true, value = "id")
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private long deckId;

	@ApiModelProperty(notes = "Id of the card, counts 1 to 3", name = "playerDeckId", required = true, value = "Player Deck Id")
	private byte playerDeckId;

	@ApiModelProperty(notes = "user the deck belongs to", name = "user", required = true, value = "user")
	@ManyToOne
	@JoinColumn(name = "player_id", nullable = false)
	private User user;

	@ApiModelProperty(notes = "Set of cards in a deck.", name = "cards", required = true, value = "Deck Cards")
	@ManyToMany(cascade = { CascadeType.ALL })
	@JoinTable(name = "player_deck_card_ids", joinColumns = @JoinColumn(name = "id") , inverseJoinColumns =
			@JoinColumn(name = "card_id")
	)
	private Set<Card> cards;

	public PlayerDeck() {
	}

	public PlayerDeck(User user, Set<Card> cards) {
		this.cards = cards;
		this.user = user;
	}

	/**
	 * @param deckId
	 * @param player_ID
	 * @param cards
	 */
	public PlayerDeck(long deckId, byte playerDeckId, User user, Set<Card> cards) {
		this.deckId = deckId;
		this.playerDeckId = playerDeckId;
		this.user = user;
		this.cards = cards;
	}

	@Override
	public String toString() {
		return "PlayerDeck [deck_id=" + deckId + ", playerDeckId=" + playerDeckId + ", profile=" + user + ", cards="
				+ cards + "]";
	}
	
	public Set<Card> getCards() {
		return cards;
	}
	
	public long getDeckId() {
		return deckId;
	}
	
	public User getUser() 
	{
		return user;
	}
	
	public byte getPlayerDeckId() 
	{
		return playerDeckId;
	}

	@Override
	public int compareTo(Card o) {
		// TODO Auto-generated method stub
		return 0;
	}
}
