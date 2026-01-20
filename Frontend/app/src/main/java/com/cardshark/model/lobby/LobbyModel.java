package com.cardshark.model.lobby;

import android.app.Activity;
import android.util.Log;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.cardshark.URLs;
import com.cardshark.VolleySingleton;
import com.cardshark.model.user.User;

import org.json.JSONException;
import org.json.JSONObject;
import org.w3c.dom.Text;

/**
 * Class that communicates with the server using Volley library. Can be used to retrieve/send
 * information regarding game lobby.
 * @author Nathan Baughman
 */
public class LobbyModel {

    /**
     * Instance variable that holds the current activity object, allowing LobbyModel to be implemented
     * from any activity class.
     */
    Activity lobbyModel;

    /**
     * Instance variable that holds the server requests in a queue using VolleySingleton object.
     */
    VolleySingleton serverQueue;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    Lobby lobby;

    boolean isLobbyFull;

    /**
     * Constructs the UserRelationModel from given activity and user. Creates a new server queue and assigns
     * it to the serverQueue instance variable.
     * @param activity - Current activity, type:Activity.
     * @param user - Current user, type:User.
     */
    public LobbyModel(Activity activity, User user) {
        this.lobbyModel = activity;
        this.user = user;
        this.serverQueue = VolleySingleton.getInstance(activity);
        lobby = new Lobby(user);
    }

    public void joinLobby(TextView playerTV, TextView statusTV, String lobbyId) {
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(Request.Method.GET, URLs.URL_JOINLOBBY + lobbyId + "&userId=" + user.getId(), null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        try {
                            Log.d("JoinLobby",response.toString());
                            JSONObject host = (JSONObject) response.get("lobbyHost");
                            playerTV.setText(host.getString("username"));
                            lobby.setLobbyID(response.getInt("lobbyId"));
                            isLobbyFull = response.getBoolean("full");
                            setStatus(statusTV);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("JoinLobby","ERROR");
                    }
                });
        serverQueue.addToRequestQueue(jsonObjectRequest);
    }

    public void createLobby(TextView playerTV, TextView statusTV) {
        JsonObjectRequest jsonObjRequest = new JsonObjectRequest(Request.Method.POST, URLs.URL_CREATELOBBY + user.getId(), null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("CreateLobbyTAG",response.toString());
                        try {
                            lobby.setLobbyID(response.getInt("lobbyId"));
                            isLobbyFull = response.getBoolean("full");
                            playerTV.setText(user.getName());
                            setStatus(statusTV);
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("CreateLobbyTAG","ERROR");
                    }
                });
        serverQueue.addToRequestQueue(jsonObjRequest);
    }

    public void setStatus(TextView countdownTV) {
        if (isLobbyFull) {
            countdownTV.setText("Starting Game . . .");
        }
        else {
            countdownTV.setText("Waiting for player 2 . . .");
        }
    }

    public Lobby getLobby() {
        return lobby;
    }
}
