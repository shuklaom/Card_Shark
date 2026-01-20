package com.cardshark.model.cardsystem;

import android.app.Activity;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.NetworkResponse;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.StringRequest;
import com.cardshark.SharedPrefManager;
import com.cardshark.URLs;
import com.cardshark.VolleySingleton;
import com.cardshark.model.cardsystem.Card;
import com.cardshark.model.cardsystem.Deck;
import com.cardshark.model.user.User;
import com.android.volley.Request;
import com.android.volley.toolbox.JsonRequest;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

/**
 * Class that communicates with the server using Volley library. Can be used to retrieve/send
 * information regarding the user deck or cards.
 * @author Nathan Baughman
 */
public class DeckModel {
    /**
     * Instance variable that holds the current activity object, allowing DeckModel to be implemented
     * from any activity class.
     */
    Activity deckModel;

    /**
     * Instance variable that holds the server requests in a queue using VolleySingleton object.
     */
    VolleySingleton serverQueue;

    /**
     * Instance variable that holds the logged in user information.
     */
    User user;

    /**
     * Constructs the DeckModel from given activity and user. Creates a new server queue and assigns
     * it to the serverQueue instance variable.
     * @param activity - Current activity, type:Activity.
     * @param user - Current user, type:User.
     */
    public DeckModel(Activity activity, User user) {
        this.deckModel = activity;
        this.user = user;
        this.serverQueue = VolleySingleton.getInstance(activity);
    }

    /**
     * Sends a string request to the server to POST a new empty deck.
     * Sets each user decks to null.
     */
    public void createEmptyDecks() {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URLs.URL_CREATE_EMPTY_DECK + user.getId(),
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("CreateEmptyDeckRequest",response);
                        user.setDeck1(null);
                        user.setDeck2(null);
                        user.setDeck3(null);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("CreateEmptyDeckRequest","ERROR");
                    }
                });
        serverQueue.addToRequestQueue(stringRequest);
    }

    /**
     * Sends a string request to the server to POST a new deck with the given deck ID and card list.
     * Sets the card list of the deck with the given deck ID.
     * @param deckId - ID of the deck to be created, type:int.
     * @param cardList - List of cards in the deck, type:ArrayList.
     */
    public void createDeck(int deckId, ArrayList<Card> cardList, String cards) {
        StringRequest stringRequest = new StringRequest(Request.Method.POST, URLs.URL_CREATEDECK + user.getId() + "?playerDeckId=" + deckId + "&cards=" + cards,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("CreateDeckRequest",response);

                        if (deckId == 1) {
                            Deck deck = new Deck(deckId);
                            deck.setCardList(cardList);
                            user.setDeck1(deck);
                        }
                        if (deckId == 2) {
                            Deck deck = new Deck(deckId);
                            deck.setCardList(cardList);
                            user.setDeck2(deck);
                        }
                        if (deckId == 3) {
                            Deck deck = new Deck(deckId);
                            deck.setCardList(cardList);
                            user.setDeck3(deck);
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("CreateDeckRequest","ERROR");
                    }
                });
        serverQueue.addToRequestQueue(stringRequest);
    }

    /**
     * Sends a json array request to the server to GET all of the user's decks. //TODO
     */
    public void getDecks(TextView textView) {
        JsonObjectRequest jsonObjRequest = new JsonObjectRequest(Request.Method.GET, URLs.URL_GETDECKS + user.getId(), null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {
                        Log.d("GetDecksRequest",response.toString());
                        textView.setText(response.toString());
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("GetDecksRequest", "ERROR");
                    }
                });
        serverQueue.addToRequestQueue(jsonObjRequest);
    }

    /**
     * Sends a string request to the server to PUT the given card in the deck with the given deck ID.
     * @param deckId - ID of the deck to be added to, type:int.
     * @param cards - Cards to be added, type:String.
     */
    public void addCardsToDeck(int deckId, String cards) {
        StringRequest stringRequest = new StringRequest(Request.Method.PUT, URLs.URL_ADDCARD + deckId + "&cards=" + cards,
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("AddCard","SUCCESS");
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("AddCard","FAILED");
            }
        });
        serverQueue.addToRequestQueue(stringRequest);
    }

    /**
     * Sends a string request to the server to DELETE the given card from the deck with the given
     * deck ID.
     * @param deckId - ID of the deck to be removed from, type:int.
     * @param card - Card to be removed, type:Card.
     */
    public void removeCardFromDeck(int deckId, Card card) {
        StringRequest stringRequest = new StringRequest(Request.Method.DELETE, URLs.URL_REMOVECARD + deckId + "&card=" + card.getCardID(),
                new Response.Listener<String>() {
                    @Override
                    public void onResponse(String response) {
                        Log.d("AddCard","SUCCESS");
                    }
                }, new Response.ErrorListener() {
            @Override
            public void onErrorResponse(VolleyError error) {
                Log.d("AddCard","FAILED");
            }
        });
        serverQueue.addToRequestQueue(stringRequest);
    }
}
