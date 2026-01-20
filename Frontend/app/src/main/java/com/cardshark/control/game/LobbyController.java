package com.cardshark.control.game;

import android.app.Activity;
import android.util.Log;
import android.widget.TextView;

import com.cardshark.model.lobby.Lobby;
import com.cardshark.model.lobby.LobbyModel;
import com.cardshark.model.user.User;

import org.w3c.dom.Text;

/**
 * Class that controls the server requests in LobbyModel.
 * @author Nathan Baughman
 */
public class LobbyController {
    /**
     * Instance variable that holds the current activity object, allowing LobbyController to be implemented
     * from any activity class.
     */
    Activity lobbyController;

    /**
     * Instance variable that holds the LobbyModel object.
     */
    LobbyModel lobbyModel;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    Lobby lobby;

    /**
     * Constructs LobbyController from activity and user. Creates a new instance of LobbyModel.
     * @param activity - Current activity, type:Activity.
     * @param user - Current user, type:User.
     */
    public LobbyController(Activity activity, User user) {
        this.lobbyController = activity;
        this.user = user;
        this.lobbyModel = new LobbyModel(activity, user);
        this.lobby = lobbyModel.getLobby();
    }

    public void joinLobby(TextView player2TV, TextView countdownTV, String lobbyId) {
        lobbyModel.joinLobby(player2TV, countdownTV, lobbyId);
    }

    public void createLobby(TextView player1TV, TextView countdownTV) {
        lobbyModel.createLobby(player1TV, countdownTV);
    }

    public void setStatus(int lobbyId, TextView statusTV) {
        lobbyModel.setStatus(statusTV);
    }
}
