package com.cardshark;

import android.content.Context;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;

/**
 * Class that controls the volley request queue.
 * @author Nathan Baughman
 */
public class VolleySingleton {
    /**
     * Instance of VolleySingleton.
     */
    private static VolleySingleton mInstance;

    /**
     * Instance of the volley request queue.
     */
    private RequestQueue mRequestQueue;

    /**
     * Context of the application.
     */
    private static Context mCtx;

    /**
     * Constructs VolleySingleton from context and initializes a new request queue.
     * @param context
     */
    private VolleySingleton(Context context) {
        mCtx = context;
        mRequestQueue = getRequestQueue();
    }

    /**
     * Returns the instance of VolleySingleton.
     * @param context - Current context, type:Context.
     * @return mInstance
     */
    public static synchronized VolleySingleton getInstance(Context context) {
        if (mInstance == null) {
            mInstance = new VolleySingleton(context);
        }
        return mInstance;
    }

    /**
     * Returns the volley request queue.
     * @return mRequestQueue
     */
    public RequestQueue getRequestQueue() {
        if (mRequestQueue == null) {
            // getApplicationContext() is key, it keeps you from leaking the
            // Activity or BroadcastReceiver if someone passes one in.
            mRequestQueue = Volley.newRequestQueue(mCtx.getApplicationContext());
        }
        return mRequestQueue;
    }

    /**
     * Adds a new request to the volley request queue.
     * @param req - Request to be added, type:Request.
     * @param <T> - Request type.
     */
    public <T> void addToRequestQueue(Request<T> req) {
        getRequestQueue().add(req);
    }
}
