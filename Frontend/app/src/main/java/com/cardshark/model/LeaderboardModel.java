package com.cardshark.model;

import android.app.Activity;
import android.util.Log;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.cardshark.URLs;
import com.cardshark.VolleySingleton;
import com.cardshark.model.user.User;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class LeaderboardModel {

    Activity leaderboardModel;

    VolleySingleton serverQueue;


    public LeaderboardModel(Activity activity) {
        this.leaderboardModel = activity;
        serverQueue = VolleySingleton.getInstance(activity);
    }

    public void getLeaders(TextView[] textViews, TextView[] scoreTVs) {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, URLs.URL_GETLEADERS, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("GetLeaders",response.toString());
                        int i = 0;
                        while (i < 10) {
                            try {
                                JSONObject place = response.getJSONObject(i);
                                textViews[i].setText(place.getString("username") + "      ");
                                scoreTVs[i].setText(String.valueOf(place.getInt("level")));
                                ++i;
                            } catch (JSONException e) {
                                e.printStackTrace();
                            }
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.d("GetLeaders","ERROR");
                    }
                });
        serverQueue.addToRequestQueue(jsonArrayRequest);
    }
}
