package com.cardshark.control.user;

import android.app.Activity;

import com.cardshark.model.user.ProfileModel;
import com.cardshark.model.user.User;

/**
 * Class that controls the server requests in ProfileModel.
 * @author Nathan Baughman
 */
public class ProfileController {
    /**
     * Instance variable that holds the current activity object, allowing ProfileController to be implemented
     * from any activity class.
     */
    Activity profileController;

    /**
     * Instance variable that holds the ProfileModel object.
     */
    ProfileModel profileModel;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    /**
     * Constructs the ProfileController from activity and user. Creates a new instance of ProfileModel.
     * @param activity - Current activity, type:Activity.
     * @param user - Current logged in user, type:User.
     */
    public ProfileController(Activity activity, User user) {
        this.profileController = activity;
        this.user = user;
        this.profileModel = new ProfileModel(activity, user);
    }

    /**
     * Controls the updating of username to newUsername.
     * @param newUsername - New username entered by the user, type:String.
     */
    public void editUsername(String newUsername) {
        user.setName(newUsername);
        profileModel.editUsername();
    }

    /**
     * Controls the updating of email to newEmail.
     * @param newEmail - New email entered by the user, type:String.
     */
    public void editEmail(String newEmail) {
        user.setEmail(newEmail);
        profileModel.editEmail();
    }

    /**
     * Controls the updating of password to newPassword.
     * @param newPassword - new password entered by the user, type:String.
     */
    public void editPassword(String newPassword) {
        user.setPassword(newPassword);
        profileModel.editPassword();
    }

    /**
     * Controls the deleting of the users profile.
     */
    public void deleteProfile() {
        profileModel.deleteProfile();
    }
}
