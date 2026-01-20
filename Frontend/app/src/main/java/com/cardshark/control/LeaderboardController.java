package com.cardshark.control;

import android.app.Activity;
import android.widget.TextView;

import com.cardshark.model.LeaderboardModel;

public class LeaderboardController {

    Activity leaderboardController;

    LeaderboardModel leaderboardModel;

    public LeaderboardController(Activity activity) {
        this.leaderboardController = activity;
        this.leaderboardModel = new LeaderboardModel(activity);
    }

    public void getLeaders(TextView[] textViews, TextView[] scoreTVs) {
        leaderboardModel.getLeaders(textViews, scoreTVs);
    }
}
