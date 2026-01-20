package com.cardshark.model.user;

import android.app.Activity;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.StringRequest;
import com.cardshark.URLs;
import com.cardshark.VolleySingleton;

/**
 * Class that communicates with the server using Volley library. Can be used to retrieve/send
 * information regarding the user profile.
 * @author Nathan Baughman
 */
public class ProfileModel {

    /**
     * Instance variable that holds the current activity object, allowing ProfileModel to be implemented
     * from any activity class.
     */
    Activity profileModel;

    /**
     * Instance variable that holds the server requests in a queue using VolleySingleton object.
     */
    VolleySingleton serverQueue;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    /**
     * Constructs the ProfileModel from given activity and user. Creates a new server queue and assigns
     * it to the serverQueue instance variable.
     * @param activity - Current activity, type:Activity.
     * @param user - Current user, type:User.
     */
    public ProfileModel(Activity activity, User user) {
        this.profileModel = activity;
        this.user = user;
        this.serverQueue = VolleySingleton.getInstance(activity);
    }

    /**
     * Sends a string request to the server to PUT a new username for the user.
     */
    public void editUsername() {
        String username = user.getName();
        String userID = user.getId();

        StringRequest stringRequest = new StringRequest(Request.Method.PUT, URLs.URL_EDITPROFILE + "username/" + userID + "?newUsername=" + username,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("RESPONSE", response);
                        Toast.makeText(profileModel, "Username updated to: " + username, Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("ERRORMSG", error.getMessage());
                        Toast.makeText(profileModel, error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        serverQueue.addToRequestQueue(stringRequest);
    }

    /**
     * Sends a string request to the server to PUT a new email for the user.
     */
    public void editEmail() {
        String userID = user.getId();
        String email = user.getEmail();

        StringRequest stringRequest = new StringRequest(Request.Method.PUT, URLs.URL_EDITPROFILE + "email/" + userID + "?newEmail=" + email,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(profileModel, "Email updated to: " + email, Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(profileModel, error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        serverQueue.addToRequestQueue(stringRequest);
    }

    /**
     * Sends a string request to the server to PUT a new password for the user.
     */
    public void editPassword() {
        String userID = user.getId();
        String password = user.getPassword();

        StringRequest stringRequest = new StringRequest(Request.Method.PUT, URLs.URL_EDITPROFILE + "password/" + userID + "?newPassword=" + password,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(profileModel, "Password updated to: " + password, Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(profileModel, error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        serverQueue.addToRequestQueue(stringRequest);
    }

    /**
     * Sends a string request to the server to DELETE the user's profile.
     */
    public void deleteProfile() {
        String id = user.getId();
        StringRequest stringRequest = new StringRequest(Request.Method.DELETE, URLs.URL_DELETEPROFILE + id,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(profileModel, "Account Deleted.", Toast.LENGTH_SHORT).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(profileModel, error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                });

        serverQueue.addToRequestQueue(stringRequest);
    }
}
