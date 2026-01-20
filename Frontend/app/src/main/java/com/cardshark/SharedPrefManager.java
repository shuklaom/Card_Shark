package com.cardshark;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.widget.Toast;

import com.cardshark.model.user.User;
import com.cardshark.view.user.LoginActivity;

/**
 * Class that monitors the logged in user and context of the application.
 * @author Nathan Baughman
 */
public class SharedPrefManager {

    /**
     * Name of the shared preference.
     */
    private static final String SHARED_PREF_NAME = "cardshark";

    /**
     * Username key.
     */
    private static final String KEY_USERNAME = "keyusername";

    /**
     * Email key.
     */
    private static final String KEY_EMAIL = "keyemail";

    /**
     * ID key.
     */
    private static final String KEY_ID = "keyid";

    /**
     * First id of game object.
     */
    private static final String id1 = "";

    /**
     * Second id of game object
     */
    private static final String id2 = "";

    /**
     * Password key.
     */
    private static final String KEY_PASSWORD = "keypassword";

    private static final byte KEY_ACTIVE_DECK = 1;

    /**
     * Instance of SharedPrefManager.
     */
    private static SharedPrefManager mInstance;

    /**
     * Context of the application.
     */
    private static Context ctx;

    /**
     * Constructs the SharedPrefManager from the context.
     * @param context
     */
    private SharedPrefManager(Context context) {
        ctx = context;
    }

    /**
     * Returns the instance of SharedPrefManager from context.
     * @param context - current context, type:Context.
     * @return mInstance
     */
    public static synchronized SharedPrefManager getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new SharedPrefManager(context);
        }
        return mInstance;
    }

    /**
     * This method will store the user data in shared preferences.
     * @param user - Current user, type:User.
     */
    public void userLogin(User user) {
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_ID, user.getId());
        editor.putString(KEY_PASSWORD, user.getPassword());
        editor.putString(KEY_USERNAME, user.getName());
        editor.putString(KEY_EMAIL, user.getEmail());
        editor.apply();
    }

    /**
     * This method will checker whether user is already logged in or not
     * @return true if user is logged in, false if user is not logged in.
     */
    public boolean isLoggedIn() {
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        return sharedPreferences.getString(KEY_USERNAME, null) != null;
    }

    /**
     * This method will give the logged in user.
     * @return user
     */
    public User getUser() {
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        User user = new User(
                sharedPreferences.getString(KEY_USERNAME, null)
        );
        user.setPassword(sharedPreferences.getString(KEY_PASSWORD, null));
        user.setEmail(sharedPreferences.getString(KEY_EMAIL,null));
        user.setId(sharedPreferences.getString(KEY_ID, null));

        return user;
    }

    /**
     * This method will logout the user
     */
    public void logout() {
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.clear();
        editor.apply();
        ctx.startActivity(new Intent(ctx, LoginActivity.class));
    }

    /**
     * This method will add a friend to the users friend list.
     */
    public void addFriend() {
        Toast.makeText(ctx.getApplicationContext(), "Friend added.", Toast.LENGTH_SHORT).show();

    }

    public void setIds(String id1, String id2)
    {
        SharedPreferences sharedPreferences = ctx.getSharedPreferences(SHARED_PREF_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(this.id1, id1);
        editor.putString(this.id2, id2);
    }

    public String[] getIds()
    {
        String[] ids = {id1, id2};
        return ids;
    }
}