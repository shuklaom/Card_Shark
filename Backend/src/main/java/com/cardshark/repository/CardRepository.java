package main.java.com.cardshark.repository;

import java.util.Optional;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import main.java.com.cardshark.inventory.card.Card;
import main.java.com.cardshark.inventory.card.CardName;
import main.java.com.cardshark.inventory.card.CardName.CardType;

/**
 * A class for handling storage, retrieval, and manipulation of card data.
 */
public interface CardRepository extends CrudRepository<Card, Integer>
{

	/**
	 * Finds the card in the database that is named with the specified name passed
	 * in.
	 * 
	 * @param cardName the card name to find
	 * @return Card with specified name.
	 */
	Optional<Card> findByCardName(CardName cardName);

	/**
	 * Function to update the hp of the card with the given id.
	 * 
	 * @param id the id of the card to update
	 * @param hp the new hp of the card
	 */
	@Modifying
	@Transactional
	@Query("UPDATE Card c SET c.hp = ?2 WHERE c.id = ?1")
	void updateHp(int id, double hp);

	/**
	 * Function to update the defence of the card with the given id.
	 * 
	 * @param id      the id of the card to update
	 * @param defence the new defence of the card
	 */
	@Modifying
	@Transactional
	@Query("UPDATE Card c SET c.defence = ?2 WHERE c.id = ?1")
	void updateDefence(int id, double defence);

	/**
	 * Function to update the attack of the card with the given id.
	 * 
	 * @param id     the id of the card to update
	 * @param attack the new attack of the card
	 */
	@Modifying
	@Transactional
	@Query("UPDATE Card c SET c.attack = ?2 WHERE c.id = ?1")
	void updateAttack(int id, double attack);
	
	/**
	 * 
	 * @param id
	 * @param cardType
	 */
	@Modifying
	@Transactional
	@Query("UPDATE Card c SET c.cardType = ?2 WHERE c.id = ?1")
	void updateCardType(int id, CardType cardType);
	
	/**
	 * 
	 * @param id
	 * @param decription
	 */
	@Modifying
	@Transactional
	@Query("UPDATE Card c SET c.decription = ?2 WHERE c.id = ?1")
	void updateDecription(int id, String decription);
}
