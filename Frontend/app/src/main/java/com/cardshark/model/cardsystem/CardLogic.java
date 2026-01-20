package com.cardshark.model.cardsystem;

public class CardLogic extends Card{

    boolean attackMode;

    /**
     * Constructor that initializes everything except cardId to null.
     *
     * @param card - Card to build off of.
     */
    public CardLogic(Card card) {
        super(card);

    }
}
