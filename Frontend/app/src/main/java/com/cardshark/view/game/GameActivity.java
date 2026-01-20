package com.cardshark.view.game;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import com.cardshark.SharedPrefManager;
import com.cardshark.control.game.GameController;
import com.cardshark.model.user.User;
import com.cardshark.view.BasicActivityFunctionality;
import com.cardshark.view.menu.MainMenuActivity;
import com.example.cardshark.R;

public class GameActivity extends BasicActivityFunctionality {

    GameController gameController;
    String[] ids;
    private Handler handler;
    private Runnable runnable;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);
        ids = SharedPrefManager.getInstance(this).getIds();
        handler = new Handler();
        runnable = new Runnable() {
            @Override
            public void run() {
                checkAndUpdate();
                handler.postDelayed(this, 1000);
            }
        };
        handler.postDelayed(runnable, 1000);

        gameController = new GameController(this, ids);
        String[][] board = gameController.getBoard();
        int x = 1;
        for(int i = 0; i < 4; i++)
        {
            for(int j = 0; j < 6; j++)
            {
                TextView view = (TextView) findViewById(R.id.textView1);
                view.setText(board[i][j]);
                x++;
            }
        }
    }

    public void checkAndUpdate()
    {
        gameController.checkAndUpdate();

    }
}
