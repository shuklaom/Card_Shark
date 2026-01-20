package com.cardshark.view;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.cardshark.control.ChatController;
import com.cardshark.view.menu.MainMenuActivity;
import com.example.cardshark.R;

public class ChatActivity extends BasicActivityFunctionality implements View.OnClickListener {
    Button connectBTN, sendBTN, backBTN;
    EditText connectET, messageET;
    TextView textView;

    ChatController chatController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chat);
        connectBTN = findViewById(R.id.connectBTN);
        sendBTN = findViewById(R.id.sendBTN);
        backBTN = findViewById(R.id.chatBackBTN);
        connectET = findViewById(R.id.connectET);
        messageET = findViewById(R.id.messageET);
        textView = findViewById(R.id.chatTV);

        chatController = new ChatController(this);

        connectBTN.setOnClickListener(this);
        sendBTN.setOnClickListener(this);
        backBTN.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
        if (view.equals(connectBTN)) {
            chatController.connectToChat(connectET, textView);
        }
        if (view.equals(sendBTN)) {
            chatController.sendMessage(messageET);
        }
        if (view.equals(backBTN)) {
            startActivity(new Intent(ChatActivity.this, MainMenuActivity.class));
        }
    }
}
