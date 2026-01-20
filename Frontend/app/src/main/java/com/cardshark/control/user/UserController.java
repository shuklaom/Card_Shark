package com.cardshark.control.user;

import android.app.Activity;

import com.cardshark.model.cardsystem.DeckModel;
import com.cardshark.model.user.UserModel;
import com.cardshark.model.user.User;

/**
 * Class that controls the server requests in UserModel.
 * @author Nathan Baughman
 */
public class UserController {
    /**
     * Instance variable that holds the current activity object, allowing UserController to be implemented
     * from any activity class.
     */
    Activity userController;

    /**
     * Constructs a new UserController from activity.
     * @param activity - Current activity, type:Activity.
     */
    public UserController(Activity activity) {
        this.userController = activity;
    }

    /**
     * Controls the registration of new user from given username, password, and email.
     * @param username - username entered by the user, type:String.
     * @param password - password entered by the user, type:String.
     * @param email - email entered by the user, type:String.
     */
    public void userRegister(String username, String password, String email) {
        User newUser = new User(username);
        newUser.setPassword(password);
        newUser.setEmail(email);

        UserModel userModel = new UserModel(userController, newUser);
        userModel.userRegister();

        DeckModel deckModel = new DeckModel(userController, newUser);
        deckModel.createEmptyDecks();
    }

    /**
     * Controls the login of an existing user from given username and password.
     * @param username - username entered by the user, type:String.
     * @param password - password entered by the user, type:String.
     */
    public void userLogin(String username, String password) {
        User user = new User(username);
        user.setPassword(password);

        UserModel userModel = new UserModel(userController, user);
        userModel.userLogin();
    }
}
