package com.example.puzzlegame;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;

public class UserUsageTracker {

    private static long enterTime = 0;

    public static void onScreenOpen(Context ctx, String screenName) {
        SharedPreferences pref = ctx.getSharedPreferences("UserUsage", Context.MODE_PRIVATE);
        SharedPreferences.Editor ed = pref.edit();

        long now = System.currentTimeMillis();
        ed.putLong("last_open_time_" + screenName, now);

        int count = pref.getInt("open_count_" + screenName, 0);
        ed.putInt("open_count_" + screenName, count + 1);

        ed.apply();

        enterTime = SystemClock.elapsedRealtime();
    }

    public static void onScreenClose(Context ctx, String screenName) {
        long used = SystemClock.elapsedRealtime() - enterTime;

        SharedPreferences pref = ctx.getSharedPreferences("UserUsage", Context.MODE_PRIVATE);
        long oldTime = pref.getLong("total_time_" + screenName, 0);

        pref.edit().putLong("total_time_" + screenName, oldTime + used).apply();
    }
}
