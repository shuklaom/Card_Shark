package com.cardshark.view.menu;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.cardshark.view.BasicActivityFunctionality;
import com.cardshark.view.ChatActivity;
import com.cardshark.view.LeaderboardActivity;
import com.cardshark.view.deck.EditDeckActivity;
import com.cardshark.view.SettingsActivity;
import com.cardshark.view.user.ProfileActivity;
import com.example.cardshark.R;
import com.cardshark.SharedPrefManager;

public class MainMenuActivity extends BasicActivityFunctionality implements View.OnClickListener {
    Button settingsBTN, profileBTN, casualBTN, rankedBTN, tournamentBTN, editDeckBTN, leaderboardBTN, chatBTN;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        if(SharedPrefManager.getInstance(this).isLoggedIn()) {
            settingsBTN = findViewById(R.id.settingsBTN);
            profileBTN = findViewById(R.id.profileBTN);
            casualBTN = findViewById(R.id.casualModeBTN);
            rankedBTN = findViewById(R.id.rankedModeBTN);
            tournamentBTN = findViewById(R.id.tournamentModeBTN);
            editDeckBTN = findViewById(R.id.editDeckBTN);
            leaderboardBTN = findViewById(R.id.leaderboardBTN);
            chatBTN = findViewById(R.id.chatBTN);

            settingsBTN.setOnClickListener(this);
            profileBTN.setOnClickListener(this);
            casualBTN.setOnClickListener(this);
            rankedBTN.setOnClickListener(this);
            tournamentBTN.setOnClickListener(this);
            editDeckBTN.setOnClickListener(this);
            leaderboardBTN.setOnClickListener(this);
            chatBTN.setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View view) {
        if(view.equals(settingsBTN)){
            Intent intent = new Intent(MainMenuActivity.this, SettingsActivity.class);
            startActivity(intent);
            finish();
        }
        if(view.equals(profileBTN)) {
            Log.d("PROFILE", SharedPrefManager.getInstance(this).getUser().getId());
            Intent intent = new Intent(MainMenuActivity.this, ProfileActivity.class);
            startActivity(intent);
            finish();
        }
        if(view.equals(casualBTN)) {
            Intent intent = new Intent(MainMenuActivity.this, CasualActivity.class);
            startActivity(intent);
            finish();
        }
        if(view.equals(rankedBTN)) {
            Intent intent = new Intent(MainMenuActivity.this, RankedActivity.class);
            startActivity(intent);
            finish();
        }
        if(view.equals(tournamentBTN)) {
            Intent intent = new Intent(MainMenuActivity.this, TournamentActivity.class);
            startActivity(intent);
            finish();
        }
        if(view.equals(editDeckBTN)) {
            Intent intent = new Intent(MainMenuActivity.this, EditDeckActivity.class);
            startActivity(intent);
            finish();
        }
        if(view.equals(leaderboardBTN)) {
            Intent intent = new Intent(MainMenuActivity.this, LeaderboardActivity.class);
            startActivity(intent);
            finish();
        }
        if(view.equals(chatBTN)) {
            Intent intent = new Intent(MainMenuActivity.this, ChatActivity.class);
            startActivity(intent);
        }
    }
}
