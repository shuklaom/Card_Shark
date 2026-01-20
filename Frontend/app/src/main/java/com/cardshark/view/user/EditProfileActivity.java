package com.cardshark.view.user;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.cardshark.control.user.ProfileController;
import com.cardshark.model.user.User;
import com.cardshark.view.BasicActivityFunctionality;
import com.example.cardshark.R;
import com.cardshark.SharedPrefManager;

public class EditProfileActivity extends BasicActivityFunctionality implements View.OnClickListener {

    EditText editTextUsername, editTextEmail, editTextPassword;
    Button saveBTN, deleteActBTN;
    ProfileController profileController;
    User user;
    SharedPrefManager instance;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editprofile);

        instance = SharedPrefManager.getInstance(this);
        user = instance.getUser();
        profileController = new ProfileController(EditProfileActivity.this, user);

        editTextUsername = findViewById(R.id.editTextUsername);
        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        saveBTN = findViewById(R.id.saveBTN);
        deleteActBTN = findViewById(R.id.deleteActBTN);

        saveBTN.setOnClickListener(this);
        deleteActBTN.setOnClickListener(this);

    }

    @Override
    public void onClick(View view) {
        if (view.equals(saveBTN)) {
            editProfile();
            finish();
            Intent intent = new Intent(EditProfileActivity.this, ProfileActivity.class);
            startActivity(intent);
        }
        if (view.equals(deleteActBTN)) {
            profileController.deleteProfile();
            instance.logout();
        }
    }

    private void editProfile() {
        final String username = editTextUsername.getText().toString().trim();
        final String email = editTextEmail.getText().toString().trim();
        final String password = editTextPassword.getText().toString().trim();


        if (TextUtils.isEmpty(username) == false) {
            profileController.editUsername(username);
        }

        if (TextUtils.isEmpty(email) == false) {
            profileController.editEmail(email);
        }

        if (TextUtils.isEmpty(password) == false) {
            profileController.editPassword(password);
        }

        instance.userLogin(user);
    }
}
