package com.cardshark.model.user;

import android.app.Activity;

import com.cardshark.VolleySingleton;
import com.cardshark.model.user.User;

/**
 * Class that communicates with the server using Volley library. Can be used to retrieve/send
 * information regarding user relations.
 * @author Nathan Baughman
 */
public class UserRelationModel {

    /**
     * Instance variable that holds the current activity object, allowing UserRelationModel to be implemented
     * from any activity class.
     */
    Activity userRelationModel;

    /**
     * Instance variable that holds the server requests in a queue using VolleySingleton object.
     */
    VolleySingleton serverQueue;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    /**
     * Constructs the UserRelationModel from given activity and user. Creates a new server queue and assigns
     * it to the serverQueue instance variable.
     * @param activity - Current activity, type:Activity.
     * @param user - Current user, type:User.
     */
    public UserRelationModel(Activity activity, User user) {
        this.userRelationModel = activity;
        this.user = user;
        this.serverQueue = VolleySingleton.getInstance(activity);
    }

    /**
     * Sends a string request to the server to PUT a friend request relation using the ID of the friend.
     * @param friendId - ID of the friend to be sent to, type:String.
     */
    public void sendFriendRequest(String friendId) {

    }

    /**
     * Sends a string request to the server to DELETE a friend relation using the ID of the friend.
     * @param friendId - ID of the friend to be removed, type:String.
     */
    public void removeFriend(String friendId) {

    }
}
