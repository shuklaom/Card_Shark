package com.cardshark.control;

import android.app.Activity;

import com.cardshark.model.SearchModel;
import com.cardshark.model.user.User;

/**
 * Class that controls the server requests in SearchModel.
 * @author Nathan Baughman
 */
public class SearchController {
    /**
     * Instance variable that holds the current activity object, allowing SearchController to be implemented
     * from any activity class.
     */
    Activity searchController;

    /**
     * Instance variable that holds the SearchModel object.
     */
    SearchModel searchModel;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    /**
     * Constructs SearchController from activity and user. Creates a new instance of SearchModel.
     * @param activity - Current activity, type:Activity.
     * @param user - Current user, type:User.
     */
    public SearchController(Activity activity, User user) {
        this.searchController = activity;
        this.user = user;
        this.searchModel = new SearchModel(activity, user);
    }
}
