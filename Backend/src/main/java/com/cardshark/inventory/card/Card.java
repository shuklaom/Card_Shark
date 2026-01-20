package main.java.com.cardshark.inventory.card;

import java.util.Set;

/**
 * @author Om Shukla
 */

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.ManyToMany;

import io.swagger.annotations.ApiModelProperty;
import main.java.com.cardshark.inventory.card.CardName.CardType;
import main.java.com.cardshark.inventory.playerdeck.PlayerDeck;

@Entity
public class Card {

	@ApiModelProperty(notes = "Id of the card", name = "id", required = true, value = "id")
	@Id
	@Column(updatable = false, nullable = false)
	private int id;
	
	@ManyToMany(mappedBy = "cards")
	private Set<PlayerDeck> decks;

	@ApiModelProperty(notes = "Type of the card", name = "cardType", required = true, value = "Card Type")
	@Enumerated(EnumType.STRING)
	private CardType cardType;

	@ApiModelProperty(notes = "Name of the card", name = "cardName", required = true, value = "Card Name")
	@Enumerated(EnumType.STRING)
	@Column(updatable = false, nullable = false)
	private CardName cardName;

	@ApiModelProperty(notes = "decription of the card", name = "decription", required = true, value = "decription")
	private String decription;

	@ApiModelProperty(notes = "hp of the card", name = "hp", required = true, value = "hp")
	private double hp;

	@ApiModelProperty(notes = "attack of the card", name = "attack", required = true, value = "attack")
	private double attack;

	@ApiModelProperty(notes = "defence of the card", name = "defence", required = true, value = "defence")
	private double defence;

	/**
	 * @param cardName
	 * @param cardType
	 * @param decription
	 * @param hp
	 * @param attack
	 * @param defence
	 * @param effect
	 * @param iD
	 */
	public Card(CardName cardName) {
		this.id = cardName.getId();
		this.cardName = cardName;
		this.cardType = cardName.getGroup();
		this.decription = cardName.getDecription();
		this.hp = cardName.getHp();
		this.attack = cardName.getAttack();
		this.defence = cardName.getDefence();
	}

	protected Card() {
	}

	/**
	 * @return the name of the card
	 */
	public CardName getCardName() {
		return cardName;
	}

	/**
	 * @return the group of the card
	 */
	public CardType getCardType() {
		return cardType;
	}

	/**
	 * @return the decription of the card
	 */
	public String getDecription() {
		return decription;
	}

	/**
	 * @return the hp of the card
	 */
	public double getHp() {
		return hp;
	}

	/**
	 * @return the attack of the card
	 */
	public double getAttack() {
		return attack;
	}

	/**
	 * @return the defence of the card
	 */
	public double getDefence() {
		return defence;
	}

	/**
	 * @return the id of the card
	 */
	public int getId() {
		return id;
	}

	@Override
	public String toString() {
		return "Card [cardName=" + cardName + ", cardType=" + cardType + ", decription=" + decription + ", hp=" + hp
				+ ", attack=" + attack + ", defence=" + defence + ", id=" + id + "]";
	}
}
