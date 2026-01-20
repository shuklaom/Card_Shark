package com.cardshark.view.game;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.cardshark.SharedPrefManager;
import com.cardshark.control.game.LobbyController;
import com.cardshark.model.lobby.Lobby;
import com.cardshark.model.user.User;
import com.cardshark.view.BasicActivityFunctionality;
import com.cardshark.view.deck.EditDeckActivity;
import com.cardshark.view.menu.MainMenuActivity;
import com.example.cardshark.R;

public class LobbyActivity extends BasicActivityFunctionality implements View.OnClickListener {
    User user;
    Button createMatchBTN, findMatchBTN, exitLobbyBTN, editDeckBTN;
    LobbyController lobbyController;
    TextView player1TV, player2TV, statusTV;
    Lobby lobby;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_lobby);
        user = SharedPrefManager.getInstance(this).getUser();
        lobbyController = new LobbyController(this, user);
        createMatchBTN = findViewById(R.id.createMatchBTN);
        findMatchBTN = findViewById(R.id.findMatchBTN);
        exitLobbyBTN = findViewById(R.id.exitLobbyBTN);
        editDeckBTN = findViewById(R.id.editDeckBTN);

        createMatchBTN.setOnClickListener(this);
        findMatchBTN.setOnClickListener(this);
        exitLobbyBTN.setOnClickListener(this);
        editDeckBTN.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.equals(createMatchBTN)) {
            setContentView(R.layout.activity_lobby2);
            player1TV = findViewById(R.id.player1TV);
            exitLobbyBTN = findViewById(R.id.lobbyExitLobbyBTN);
            editDeckBTN = findViewById(R.id.lobbyEditDeckBTN);
            statusTV = findViewById(R.id.statusTV);

            editDeckBTN.setOnClickListener(this);
            exitLobbyBTN.setOnClickListener(this);

            lobbyController.createLobby(player1TV, statusTV);
        }
        if (view.equals(findMatchBTN)) {
            setContentView(R.layout.activity_lobby2);
            statusTV = findViewById(R.id.statusTV);
            player2TV = findViewById(R.id.player2TV);
            player1TV = findViewById(R.id.player1TV);
            player1TV.setText(user.getName());
            exitLobbyBTN = findViewById(R.id.lobbyExitLobbyBTN);
            editDeckBTN = findViewById(R.id.lobbyEditDeckBTN);

            editDeckBTN.setOnClickListener(this);
            exitLobbyBTN.setOnClickListener(this);

            lobbyController.joinLobby(player2TV, statusTV, "any");
        }
        if (view.equals(exitLobbyBTN)) {
            startActivity(new Intent(LobbyActivity.this, MainMenuActivity.class));
        }
        if (view.equals(editDeckBTN)) {
            startActivity(new Intent(LobbyActivity.this, EditDeckActivity.class));
        }
    }
}
