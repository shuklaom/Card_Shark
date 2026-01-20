package com.cardshark.model;

import android.app.Activity;

import com.cardshark.VolleySingleton;
import com.cardshark.model.user.User;

/**
 * Class that communicates with the server using Volley library. Can be used to retrieve/send
 * information regarding user search.
 * @author Nathan Baughman
 */
public class SearchModel {

    /**
     * Instance variable that holds the current activity object, allowing SearchModel to be implemented
     * from any activity class.
     */
    Activity searchModel;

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
    public SearchModel(Activity activity, User user) {
        this.searchModel = activity;
        this.user = user;
        this.serverQueue = VolleySingleton.getInstance(activity);
    }
}
