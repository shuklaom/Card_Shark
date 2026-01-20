package com.cardshark.view.user;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.cardshark.SharedPrefManager;
import com.cardshark.model.user.User;
import com.cardshark.view.BasicActivityFunctionality;
import com.example.cardshark.R;

public class UserPageActivity extends BasicActivityFunctionality implements View.OnClickListener {
    TextView friendName, friendEmail, friendId;
    Button btnAddFriend;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_friend);
        friendName = findViewById(R.id.friendUsername);
        friendEmail = findViewById(R.id.friendEmail);
        friendId = findViewById(R.id.friendId);
        btnAddFriend = findViewById(R.id.buttonAddFriend);

        User user = SharedPrefManager.getInstance(this).getUser();

        friendName.setText(user.getName());
        friendEmail.setText(user.getEmail());
        friendId.setText(user.getId());
        btnAddFriend.setOnClickListener(this);

    }

    public void onClick(View view){
        if(view.equals(btnAddFriend)){
            SharedPrefManager.getInstance(getApplicationContext()).addFriend();
        }
    }
}
