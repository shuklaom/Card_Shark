package com.cardshark.model.game;

import android.app.Activity;
import android.util.Log;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.cardshark.SharedPrefManager;
import com.cardshark.URLs;
import com.cardshark.VolleySingleton;
import com.cardshark.model.cardsystem.Card;
import com.cardshark.model.cardsystem.Deck;
import com.cardshark.model.user.User;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class GameModel {

    Activity gameModel;
    String gameURL;
    String[] ids;
    int turnOrder;
    String[][] board;
    ArrayList<Card> cardsInHand = new ArrayList<>();

    VolleySingleton serverQueue;

    public GameModel(Activity activity, String[] ids) {
        this.gameModel = activity;
        this.ids = ids;
        board = new String[4][6];
        this.serverQueue = VolleySingleton.getInstance(activity);
        gameURL = URLs.URL_GAME + ids[0] + "/" + ids[1] + "/";
        createGame();
        assignTurn();
        updateBoard();
    }

    public String[][] getBoard()
    {
        return board;
    }

    public void createGame() {
        JsonObjectRequest jsonObjRequest = new JsonObjectRequest(Request.Method.POST, gameURL + "create", null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("CreateGameTAG", response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("CreateGameTAG", "ERROR");
                    }
                });
        serverQueue.addToRequestQueue(jsonObjRequest);
    }

    public void assignTurn() {
        StringRequest jsonObjRequest = new StringRequest(Request.Method.GET, gameURL + "get/turnOrder",
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("TURN ORDER", "Turn order obtained.");
                        turnOrder = Integer.getInteger(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("TURN ORDER", "Failure");
                    }
                });
        serverQueue.addToRequestQueue(jsonObjRequest);
    }

    public void updateBoard() {
        JsonObjectRequest jsonObjRequest = new JsonObjectRequest(Request.Method.POST, gameURL + "create", null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("CreateGameTAG", response.toString());
                        JSONArray jsonArray = null;
                        try {
                            jsonArray = new JSONArray(response.toString());
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONArray childJsonArray = jsonArray.getJSONArray(i);
                                for (int j = 0; j < childJsonArray.length(); j++) {
                                    JSONObject contentJsonObject = childJsonArray.getJSONObject(j);
                                    if(!contentJsonObject.isNull("cardName"))
                                    {
                                        board[i][j] = contentJsonObject.getString("id");
                                    }
                                    else
                                    {
                                        board[i][j] = null;
                                    }
                                }
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("CreateGameTAG", "ERROR");
                    }
                });
        serverQueue.addToRequestQueue(jsonObjRequest);
    }

    public int getTurn()
    {
        int[] turn = {0};
        StringRequest jsonObjRequest = new StringRequest(Request.Method.GET, gameURL + "get/turn",
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("TURN ORDER", "Turn order obtained.");
                        turn[0] = Integer.getInteger(response);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("TURN ORDER", "Failure");
                    }
                });
        serverQueue.addToRequestQueue(jsonObjRequest);
        return turn[0];
    }

    public ArrayList<Card> getCardsInHand()
    {
        cardsInHand.clear();
        JsonObjectRequest jsonObjRequest = new JsonObjectRequest(Request.Method.POST, gameURL + "get/hand", null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("CreateGameTAG", response.toString());
                        JSONArray jsonArray = null;
                        try {
                            jsonArray = new JSONArray(response.toString());
                            for (int i = 0; i < jsonArray.length(); i++) {
                                JSONObject childJsonObject = jsonArray.getJSONObject(i);
                                Card card = new Card(childJsonObject.getInt("id"));
                                card.setCardName(childJsonObject.getString("cardName"));
                                card.setCardType(childJsonObject.getString("cardType"));
                                cardsInHand.add(card);
                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("CreateGameTAG", "ERROR");
                    }
                });
        serverQueue.addToRequestQueue(jsonObjRequest);
        return cardsInHand;
    }


}
