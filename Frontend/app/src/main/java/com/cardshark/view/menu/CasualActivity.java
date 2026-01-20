package com.cardshark.view.menu;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.cardshark.SharedPrefManager;
import com.cardshark.model.user.User;
import com.cardshark.view.BasicActivityFunctionality;
import com.cardshark.view.game.LobbyActivity;
import com.example.cardshark.R;

public class CasualActivity extends BasicActivityFunctionality implements View.OnClickListener {
    Button startMatchBTN;
    User user;
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_casual);

        user = SharedPrefManager.getInstance(this).getUser();

        startMatchBTN = findViewById(R.id.startMatchBTN);
        startMatchBTN.setOnClickListener(this);
    }
    @Override
    public void onClick(View view) {
        if (view.equals(startMatchBTN)) {
            Intent intent = new Intent(CasualActivity.this, LobbyActivity.class);
            startActivity(intent);
        }
    }
}
