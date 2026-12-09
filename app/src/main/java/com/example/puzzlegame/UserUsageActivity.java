package com.example.puzzlegame;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class UserUsageActivity extends AppCompatActivity {


    String[] screens = {
            "MainActivity",
            "DifficultySelect",
            "LevelSelect",
            "GameActivity",
            "WinActivity",
            "BestRecord",
            "UserUsage"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_usage);
        RecyclerView rcv = findViewById(R.id.rcvUsage);
        rcv.setLayoutManager(new LinearLayoutManager(this));

        SharedPreferences pref = getSharedPreferences("UserUsage", MODE_PRIVATE);
        List<UserUsageModel> list = new ArrayList<>();

        for (String s : screens) {
            int count = pref.getInt("open_count_" + s, 0);
            long last = pref.getLong("last_open_time_" + s, 0);
            long total = pref.getLong("total_time_" + s, 0);

            list.add(new UserUsageModel(s, count, last, total));
        }

        rcv.setAdapter(new UserUsageAdapter(list));
    }

    @Override
    protected void onResume() {
        super.onResume();
        UserUsageTracker.onScreenOpen(this, "UserUsage");
    }

    @Override
    protected void onPause() {
        super.onPause();
        UserUsageTracker.onScreenClose(this, "UserUsage");
    }
}
