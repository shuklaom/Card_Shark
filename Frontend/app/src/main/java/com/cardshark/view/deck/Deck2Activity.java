package com.cardshark.view.deck;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.widget.Toolbar;

import com.cardshark.SharedPrefManager;
import com.cardshark.model.user.User;
import com.cardshark.view.BasicActivityFunctionality;
import com.example.cardshark.R;

public class Deck2Activity extends BasicActivityFunctionality implements View.OnClickListener {
    Button deck1BTN, deck2BTN, deck3BTN;
    Toolbar toolbar;
    Intent intent;

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_deck2);
        if(SharedPrefManager.getInstance(this).isLoggedIn()) {
            User user = SharedPrefManager.getInstance(this).getUser();
            toolbar = findViewById(R.id.toolbar);
            setSupportActionBar(toolbar);

            deck1BTN = findViewById(R.id.deck1BTN);
            deck2BTN = findViewById(R.id.deck2BTN);
            deck3BTN = findViewById(R.id.deck3BTN);

            deck1BTN.setOnClickListener(this);
            deck2BTN.setOnClickListener(this);
            deck3BTN.setOnClickListener(this);



        }
    }

    @Override
    public void onClick(View view) {
        if (view.equals(deck1BTN)) {
            intent = new Intent(Deck2Activity.this, Deck1Activity.class);
            startActivity(intent);
        }
        if (view.equals(deck2BTN)) {
            intent = new Intent(Deck2Activity.this, Deck2Activity.class);
            startActivity(intent);
        }
        if (view.equals(deck3BTN)) {
            intent = new Intent(Deck2Activity.this, Deck3Activity.class);
            startActivity(intent);
        }
    }
}
