package com.example.puzzlegame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class WinActivity extends AppCompatActivity {

    private TextView tvCurrentTime, tvBestTime, tvCongrat;
    private Button btnPlayAgain, btnBackHome;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_win);

        tvCurrentTime = findViewById(R.id.tvCurrentTime);
        tvBestTime = findViewById(R.id.tvBestTime);
        tvCongrat = findViewById(R.id.tvCongrat);

        btnPlayAgain = findViewById(R.id.btnPlayAgain);
        btnBackHome = findViewById(R.id.btnBackHome);

        int time = getIntent().getIntExtra("time", 0);
        // ------- HIỂN THỊ THỜI GIAN VỪA HOÀN THÀNH -------
        int m = time / 60;
        int s = time % 60;
        tvCurrentTime.setText("Thời gian hoàn thành: " + String.format("%02d:%02d", m, s));

        int level = getIntent().getIntExtra("level", 1);
        int gridSize = getIntent().getIntExtra("gridSize", 3);

        tvCongrat.setText("Bạn đã hoàn thành Ải " + level + " (" + gridSize + "x" + gridSize + ")!");

        // ------- LƯU TRẠNG THÁI ẢI HOÀN THÀNH -------
        SharedPreferences prog = getSharedPreferences("Progress", MODE_PRIVATE);

        // lưu ải đã hoàn thành: completed_gridSize_level
        String doneKey = "done_" + gridSize + "_" + level;
        if (!prog.getBoolean(doneKey, false)) {
            prog.edit().putBoolean(doneKey, true).apply();

            // tăng tiến độ tổng
            String totalKey = "progress_" + gridSize;
            int old = prog.getInt(totalKey, 0);
            prog.edit().putInt(totalKey, old + 1).apply();
        }

        // ------- LƯU BEST TIME -------
        SharedPreferences pref = getSharedPreferences("BestTimes", MODE_PRIVATE);

        String key = "best_time_level_" + level + "_grid_" + gridSize;

        int oldBest = pref.getInt(key, Integer.MAX_VALUE);

        if (time < oldBest) {
            pref.edit().putInt(key, time).apply();
            oldBest = time;
        }

        if (oldBest == Integer.MAX_VALUE) {
            tvBestTime.setText("Kỷ lục: Chưa có");
        } else {
            int m2 = oldBest / 60;
            int s2 = oldBest % 60;
            tvBestTime.setText("Kỷ lục: " + String.format("%02d:%02d", m2, s2));
        }

        btnPlayAgain.setOnClickListener(v -> finish());
        btnBackHome.setOnClickListener(v -> startActivity(new Intent(this, MainActivity.class)));
    }
    @Override
    protected void onResume() {
        super.onResume();
        UserUsageTracker.onScreenOpen(this, "WinActivity");
    }

    @Override
    protected void onPause() {
        super.onPause();
        UserUsageTracker.onScreenClose(this, "WinActivity");
    }
}
