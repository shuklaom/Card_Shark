package com.cardshark.control.user;

import android.app.Activity;

import com.cardshark.model.user.User;
import com.cardshark.model.user.UserRelationModel;

/**
 * Class that controls the server requests in UserRelationModel.
 * @author Nathan Baughman
 */
public class UserRelationController {
    /**
     * Instance variable that holds the current activity object, allowing UserRelationController to be implemented
     * from any activity class.
     */
    Activity userRelationController;

    /**
     * Instance variable that holds the UserRelationModel object.
     */
    UserRelationModel userRelationModel;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    /**
     * Constructs the UserRelationController from activity and user. Creates a new instance of UserRelationModel.
     * @param activity - Current activity, type:Activity.
     * @param user - Current user, type:User.
     */
    public UserRelationController(Activity activity, User user) {
        this.userRelationController = activity;
        this.user = user;
        this.userRelationModel = new UserRelationModel(activity, user);
    }

    /**
     * Controls the sending of friend requests to friend with friendId.
     * @param friendId - ID of the friend to which the friend request is being sent, type:String.
     */
    public void sendFriendRequest(String friendId) {
        userRelationModel.sendFriendRequest(friendId);
    }

    /**
     * Controls the removal of friend with friendId.
     * @param friendId - ID of the friend that will be removed.
     */
    public void removeFriend(String friendId) {
        userRelationModel.removeFriend(friendId);
    }
}
