package com.cardshark.model.cardsystem;

/**
 * Card class containing information on each individual card.
 * @author Nathan Baughman
 */
public class Card {
    private String cardName, cardType, description, effect;
    private double hp, attack, defence;
    private int cardID;

    /**
     * Constructor that initializes everything except cardId to null.
     * @param cardID - Card's ID, type:String.
     */
    public Card(int cardID) {
        this.cardID = cardID;
        this.cardName = null;
        this.cardType = null;
        this.description = null;
        this.effect = null;
        this.hp = 0;
        this.attack = 0;
        this.defence = 0;
    }

    public Card(Card card)
    {
        this.cardID = card.getCardID();
        this.cardName = card.getCardName();
        this.cardType = card.getCardType();
        this.description = card.getDescription();
        this.effect = card.getEffect();
        this.hp = card.getHp();
        this.attack = card.getAttack();
        this.defence = card.getDefence();
    }

    /**
     * Gets the card ID.
     * @return cardID
     */
    public int getCardID() {
        return cardID;
    }

    /**
     * Sets the card ID.
     * @param cardID - ID of the card, type:String.
     */
    public void setCardID(int cardID) {
        this.cardID = cardID;
    }

    /**
     * gets the Card name.
     * @return cardName
     */
    public String getCardName() {
        return cardName;
    }

    /**
     * Sets the Card name.
     * @param cardName - Name of the card, type:String.
     */
    public void setCardName(String cardName) {
        this.cardName = cardName;
    }

    /**
     * Gets the card's attack value.
     * @return attack
     */
    public double getAttack() {
        return attack;
    }

    /**
     * Sets the card's attack value.
     * @param attack - Card's attack value, type:double.
     */
    public void setAttack(double attack) {
        this.attack = attack;
    }

    /**
     * Gets the card's defence level.
     * @return defence
     */
    public double getDefence() {
        return defence;
    }

    /**
     * Sets the card's defence level.
     * @param defence - Card's defence value, type:double.
     */
    public void setDefence(double defence) {
        this.defence = defence;
    }

    /**
     * Gets the card's HP level.
     * @return hp
     */
    public double getHp() {
        return hp;
    }

    /**
     * Sets the card's hp level
     * @param hp - Card's HP value, type:double.
     */
    public void setHp(double hp) {
        this.hp = hp;
    }

    /**
     * Gets the card's type.
     * @return cardType
     */
    public String getCardType() {
        return cardType;
    }

    /**
     * Sets the card's type.
     * @param cardType - Card's type, type:String.
     */
    public void setCardType(String cardType) {
        this.cardType = cardType;
    }

    /**
     * Gets the card's description.
     * @return description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Sets the card's description.
     * @param description - Card's description, type:String.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Gets the card's effect.
     * @return effect
     */
    public String getEffect() {
        return effect;
    }

    /**
     * Sets the card's effect.
     * @param effect - Cards effect, type:String.
     */
    public void setEffect(String effect) {
        this.effect = effect;
    }
}
