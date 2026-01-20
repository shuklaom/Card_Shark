package com.cardshark.view.user;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.JsonObjectRequest;
import com.cardshark.model.user.User;
import com.cardshark.view.BasicActivityFunctionality;
import com.example.cardshark.R;
import com.cardshark.SharedPrefManager;
import com.cardshark.URLs;
import com.cardshark.VolleySingleton;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class ProfileActivity extends BasicActivityFunctionality implements View.OnClickListener{

    TextView id,userName,userEmail;
    Button btnLogout, btnEditProfile, btnSearch;
    EditText editSearch;
    String searchResponse;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);
        if(SharedPrefManager.getInstance(this).isLoggedIn()){
            id = findViewById(R.id.textViewId);
            userName = findViewById(R.id.textViewUsername);
            userEmail = findViewById(R.id.textViewEmail);
            btnLogout = findViewById(R.id.buttonLogout);
            btnEditProfile = findViewById(R.id.buttonEditProfile);
            btnSearch = findViewById(R.id.buttonSearch);
            editSearch = findViewById(R.id.editTextSearch);
            User user = SharedPrefManager.getInstance(this).getUser();

            id.setText(user.getId());
            userEmail.setText(user.getEmail());
            userName.setText(user.getName());

            btnLogout.setOnClickListener(this);
            btnEditProfile.setOnClickListener(this);
            btnSearch.setOnClickListener(this);
        }
        else{
            Intent  intent = new Intent(ProfileActivity.this, LoginActivity.class);
            startActivity(intent);
            finish();
        }
    }
    public void onClick(View view){
        if(view.equals(btnLogout)){
            SharedPrefManager.getInstance(getApplicationContext()).logout();
        }
        if(view.equals(btnEditProfile)) {
            Intent  intent = new Intent(ProfileActivity.this, EditProfileActivity.class);
            startActivity(intent);
            finish();
        }
        if(view.equals(btnSearch)) {
            userSearch(editSearch.getText().toString().trim());
        }
    }

    private void userSearch(String query) {
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, URLs.URL_SEARCH + query, null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("ERRORTAG:Searched User", response.toString());

                        searchResponse = response.toString();

                        User user = new User(query);

                        SharedPrefManager.getInstance(getApplicationContext()).userLogin(user);
                        //starting the profile activity
                        //finish();
                        //startActivity(new Intent(MainActivity.this, UserPageActivity.class));

                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), error.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                })
        {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("username", query);
                return params;
            }
        };

        VolleySingleton.getInstance(this).addToRequestQueue(jsonArrayRequest);

        JsonObjectRequest jsonObjRequest = new JsonObjectRequest(Request.Method.GET, URLs.URL_LOGIN + query, null,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject response) {

                        //if no error in response
                        try {
                            if (response.has("username")) {
                                //Toast.makeText(getApplicationContext(), obj.getString("message"), Toast.LENGTH_SHORT).show();

                                User user = new User(
                                        response.getString("username")
                                );
                                user.setId(response.getString("id"));
                                user.setEmail(response.getString("email"));
                                SharedPrefManager.getInstance(getApplicationContext()).userLogin(user);

                                finish();
                                startActivity(new Intent(ProfileActivity.this, UserPageActivity.class));

                            } else {
                                Toast.makeText(getApplicationContext(), "Invalid User", Toast.LENGTH_SHORT).show();

                            }
                        } catch (JSONException e) {
                            e.printStackTrace();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Toast.makeText(getApplicationContext(), "Invalid User, type the full username. Search results:" + searchResponse, Toast.LENGTH_SHORT).show();
                    }
                })
        {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("username", query);
                return params;
            }
        };

        VolleySingleton.getInstance(this).addToRequestQueue(jsonObjRequest);

    }
}
