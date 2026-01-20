package com.cardshark.model.cardsystem;

import com.cardshark.model.cardsystem.Card;

import java.util.ArrayList;

/**
 * Deck class that holds an array list of card objects. Each user has three separate decks, each with
 * a deckId of 1, 2, or 3.
 * @author Nathan Baughman
 */
public class Deck {
    /**
     * An array list of Card objects that are included in the deck.
     */
    private ArrayList<Card> cardList;

    /**
     * A unique Id that determines which user deck it represents. Must be 1, 2, or 3.
     */
    private int deckId;

    /**
     * Constructs the deck and sets the deck ID based on the input parameter. Initializes the
     * cardList to null.
     * @param deckId - Deck's ID, type:int.
     */
    public Deck(int deckId) {
        this.deckId = deckId;
        this.cardList = null;
    }

    /**
     * Gets the deck ID.
     * @return deckId
     */
    public int getDeckId() {
        return deckId;
    }

    /**
     * Sets the deck ID.
     * @param deckId - ID of the deck, type:int
     */
    public void setDeckId(int deckId) {
        this.deckId = deckId;
    }

    /**
     * Gets the list of card objects included in the deck.
     * @return cardList
     */
    public ArrayList<Card> getCardList() {
        return cardList;
    }

    /**
     * Sets the card list for deck.
     * @param cardList - List of cards in the deck, type:ArrayList.
     */
    public void setCardList(ArrayList<Card> cardList) {
        this.cardList = cardList;
    }

    /**
     * Adds a card object to the card list.
     * @param card - Card object to be added to the deck, type:Card.
     */
    public void addCard(Card card) {
        cardList.add(card);
    }

    /**
     * Removes a card from the card list.
     * @param card - Card to be removed from the deck, type:Card.
     */
    public void removeCard(Card card) {
        cardList.remove(card);
    }
}
