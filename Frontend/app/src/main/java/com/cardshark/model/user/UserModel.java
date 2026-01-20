package com.cardshark.model.user;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.cardshark.SharedPrefManager;
import com.cardshark.URLs;
import com.cardshark.VolleySingleton;
import com.cardshark.view.menu.MainMenuActivity;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

/**
 * Class that communicates with the server using Volley library. Can be used to retrieve/send
 * information regarding registering a new user or logging in an existing user.
 * @author Nathan Baughman
 */
public class UserModel {

    /**
     * Instance variable that holds the current activity object, allowing UserModel to be implemented
     * from any activity class.
     */
    Activity userModel;

    /**
     * Instance variable that holds the server requests in a queue using VolleySingleton object.
     */
    VolleySingleton serverQueue;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    /**
     * Constructs the UserModel from given activity and user. Creates a new server queue and assigns
     * it to the serverQueue instance variable.
     * @param activity - Current activity, type:Activity.
     * @param user - Current user, type:User.
     */
    public UserModel(Activity activity, User user) {
        this.userModel = activity;
        this.user = user;
        this.serverQueue = VolleySingleton.getInstance(userModel);
    }

    /**
     * Sends a string request to the server to POST new user information upon registration. Calls
     * UserModel.userLogin() inside the string request to chain server requests.
     */
    public void userRegister() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URLs.URL_REGISTER + "username=" + user.getName() + "&email=" + user.getEmail() + "&password=" + user.getPassword(),
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Toast.makeText(userModel, "Registration Complete", Toast.LENGTH_SHORT).show();
                        Log.d("REGISTER", "Success");
                        userLogin();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(userModel, "Unable to register user", Toast.LENGTH_SHORT).show();
                        Log.d("REGISTER", "Failure");
                    }
                });

        serverQueue.addToRequestQueue(stringRequest);
    }

    /**
     * Sends a JSON object request to the server to GET user information using username. Verifies
     * password entered is the same as the password retrieved from the server.
     */
    public void userLogin() {
        String username = user.getName();
        String password = user.getPassword();
        JsonObjectRequest jsonRequest = new JsonObjectRequest(Request.Method.GET, URLs.URL_LOGIN + username, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            //if no error in response
                            if (response.has("username")) {

                                //creating a new user object
                                User user = new User(
                                        response.getString("username")
                                );

                                //setting profile information from response
                                user.setPassword(response.getString("password"));
                                Log.d("PASSWORD", response.getString("password"));
                                user.setEmail(response.getString("email"));
                                user.setId(response.getString("id"));

                                if (password.equals(user.getPassword())) {
                                    //storing the user in shared preferences
                                    SharedPrefManager.getInstance(userModel).userLogin(user);
                                    userModel.finish();
                                    userModel.startActivity(new Intent(userModel, MainMenuActivity.class));
                                }
                                else {
                                    Toast.makeText(userModel, "Login Incorrect.", Toast.LENGTH_SHORT).show();
                                }
                            } else {
                                Toast.makeText(userModel, response.getString("message"), Toast.LENGTH_SHORT).show();
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(userModel, "User does not exist", Toast.LENGTH_SHORT).show();

                    }
                })
        {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("username", username);
                params.put("password", password);
                return params;
            }
        };

        serverQueue.getInstance(userModel).addToRequestQueue(jsonRequest);
    }
}
