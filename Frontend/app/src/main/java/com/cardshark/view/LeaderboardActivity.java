package com.cardshark.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.cardshark.control.LeaderboardController;
import com.cardshark.model.user.User;
import com.cardshark.view.menu.CasualActivity;
import com.cardshark.view.menu.MainMenuActivity;
import com.example.cardshark.R;

import java.util.ArrayList;

public class LeaderboardActivity extends BasicActivityFunctionality implements View.OnClickListener {
    TextView[] textViews;
    TextView[] scoreTVs;
    TextView leaderboardTV;
    Button backBTN;
    LeaderboardController leaderboardController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        leaderboardTV = findViewById(R.id.leaderboardTV);
        backBTN = findViewById(R.id.leaderboardBackBTN);
        backBTN.setOnClickListener(this);

        textViews = new TextView[10];
        scoreTVs = new TextView[10];
        textViews[0] = findViewById(R.id.firstPlaceTV);
        scoreTVs[0] = findViewById(R.id.firstPlaceScoreTV);
        textViews[1] = findViewById(R.id.secondPlaceTV);
        scoreTVs[1] = findViewById(R.id.secondPlaceScoreTV);
        textViews[2] = findViewById(R.id.thirdPlaceTV);
        scoreTVs[2] = findViewById(R.id.thirdPlaceScoreTV);
        textViews[3] = findViewById(R.id.fourthPlaceTV);
        scoreTVs[3] = findViewById(R.id.fourthPlaceScoreTV);
        textViews[4] = findViewById(R.id.fifthPlaceTV);
        scoreTVs[4] = findViewById(R.id.fifthPlaceScoreTV);
        textViews[5] = findViewById(R.id.sixthPlaceTV);
        scoreTVs[5] = findViewById(R.id.sixthPlaceScoreTV);
        textViews[6] = findViewById(R.id.seventhPlaceTV);
        scoreTVs[6] = findViewById(R.id.seventhPlaceScoreTV);
        textViews[7] = findViewById(R.id.eighthPlaceTV);
        scoreTVs[7] = findViewById(R.id.eighthPlaceScoreTV);
        textViews[8] = findViewById(R.id.ninthPlaceTV);
        scoreTVs[8] = findViewById(R.id.ninthPlaceScoreTV);
        textViews[9] = findViewById(R.id.tenthPlaceTV);
        scoreTVs[9] = findViewById(R.id.tenthPlaceScoreTV);

        leaderboardController = new LeaderboardController(this);
        leaderboardController.getLeaders(textViews, scoreTVs);
    }

    @Override
    public void onClick(View view) {
        if (view.equals(backBTN)) {
            Intent intent = new Intent(LeaderboardActivity.this, MainMenuActivity.class);
            startActivity(intent);
        }
    }
}
