package com.cardshark.control.game;

import android.app.Activity;
import android.util.Log;
import android.widget.EditText;

import com.cardshark.URLs;
import com.cardshark.model.cardsystem.Card;
import com.cardshark.model.game.GameModel;

import org.java_websocket.client.WebSocketClient;
import org.java_websocket.drafts.Draft;
import org.java_websocket.drafts.Draft_6455;
import org.java_websocket.handshake.ServerHandshake;

import java.net.URI;
import java.net.URISyntaxException;

public class GameController {

    Activity gameController;
    GameModel gameModel;

    public GameController(Activity activity, String[] ids) {
        this.gameController = activity;
        this.gameModel = new GameModel(activity, ids);
    }

    public void checkAndUpdate()
    {
        gameModel.updateBoard();
    }

    public String[][] getBoard()
    {
        return  gameModel.getBoard();
    }

}
