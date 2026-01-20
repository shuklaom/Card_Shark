package com.cardshark.model.user;

import com.cardshark.model.Friend;
import com.cardshark.model.cardsystem.Deck;

import java.util.ArrayList;

/**
 * User object class holds information regarding the user that is currently logged in.
 *
 * @author Nathan Baughman
 */
public class User {
    /**
     * ID of the user.
     */
    private String id;

    /**
     * User's password.
     */
    private String password;

    /**
     * User's username.
     */
    private String username;

    /**
     * User's email.
     */
    private String email;

    /**
     * List of user's friends.
     */
    ArrayList<Friend> friendList;

    /**
     * User's first deck.
     */
    Deck deck1;

    /**
     * User's second deck.
     */
    Deck deck2;

    /**
     * User's third deck.
     */
    Deck deck3;

    int score;

    /**
     * Constructor for the current user object. Requires only username and sets everything else to null.
     *
     * @param username - Username of the user, type:String
     */
    public User(String username) {
        this.id = "";
        this.password = null;
        this.email = null;
        this.username = username;
        this.friendList = null;
        this.deck1 = new Deck(1);
        this.deck2 = new Deck(2);
        this.deck3 = new Deck(3);
        this.score = 0;
    }

    /**
     * Returns the id of the logged in user.
     *
     * @return id
     */
    public String getId() {
        return id;
    }

    /**
     * Sets the id of the logged in user.
     *
     * @param id - ID of the user, type:String.
     */
    public void setId(String id) {
        this.id = id;
    }

    /**
     * Gets the name of the logged in user.
     *
     * @return username
     */
    public String getName() {
        return username;
    }

    /**
     * Sets the user password.
     *
     * @param password - User's password, type:String.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Gets the password of the logged in user.
     *
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the username of the logged in user.
     *
     * @param username - User's username, type:String.
     */
    public void setName(String username) {
        this.username = username;
    }

    /**
     * Gets the email of the user.
     *
     * @return email
     */
    public String getEmail() {
        return email;
    }

    /**
     * Sets thr email of the user.
     *
     * @param email - User's username, type:String.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Adds a friend to the user's friends list.
     *
     * @param friend - Friend to be added, type:Friend.
     */
    public void addFriend(Friend friend) {
        friendList.add(friend);
    }

    /**
     * Removes a friend from the user's friends list.
     *
     * @param friend - Friend to be removed, type:Friend.
     */
    public void removeFriend(Friend friend) {
        friendList.remove(friendList.get(friendList.indexOf(friend)));
    }

    /**
     * Gets user's deck using the deck id.
     *
     * @param deckId - ID of the deck to be returned.
     * @return deck
     */
    public Deck getDeck(int deckId) {
        if (deckId == 1) {
            return deck1;
        }
        if (deckId == 2) {
            return deck2;
        }
        if (deckId == 3) {
            return deck3;
        } else {
            return null;
        }
    }

    /**
     * Sets deck number 1.
     *
     * @param deck - Deck object to be assigned deck number 1.
     */
    public void setDeck1(Deck deck) {
        this.deck1 = deck;
    }

    /**
     * Sets deck number 2.
     *
     * @param deck - Deck object to be assigned deck number 2.
     */
    public void setDeck2(Deck deck) {
        this.deck2 = deck;
    }

    /**
     * Sets deck number 3.
     *
     * @param deck - Deck object to be assigned deck number 3.
     */
    public void setDeck3(Deck deck) {
        this.deck3 = deck;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getScore() {
        return this.score;
    }
}
