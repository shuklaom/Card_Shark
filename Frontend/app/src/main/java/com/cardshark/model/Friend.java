package com.cardshark.model;

/**
 * Class that defines a friend object.
 * @author Nathan Baughman
 */
public class Friend {
    /**
     * Friend's User ID.
     */
    private String id;

    /**
     * Friend's username.
     */
    private String username;

    /**
     * Constructs a new friend object from friend's user ID. Initializes friend username to null
     * @param id - Friend's ID, type:String.
     */
    public Friend(String id) {
        this.id = id;
        this.username = null;
    }

    /**
     * Constructs a new friend object from friend's user ID and username.
     * @param id - Friend's user ID, type:String.
     * @param username - Friend's username, type:String.
     */
    public Friend(String id, String username) {
        this.id = id;
        this.username = username;
    }

    /**
     * Gets friend's user ID.
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * Gets friend's username.
     * @return id
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Sets friend's username.
     * @param username - Friend's username, type:String.
     */
    public void setUsername(String username) {
        this.username = username;
    }
}
