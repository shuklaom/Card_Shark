package com.cardshark.view.menu;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.cardshark.view.BasicActivityFunctionality;
import com.example.cardshark.R;

public class TournamentActivity extends BasicActivityFunctionality implements View.OnClickListener {
    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tournament);
    }
    @Override
    public void onClick(View view) {

    }
}
