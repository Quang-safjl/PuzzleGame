package com.example.puzzlegame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class DifficultySelectActivity extends AppCompatActivity {

    TextView progEasy, progNormal, progHard, progVeryHard, progPro, progLegend, progNightmare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_difficulty_select);

        // Ánh xạ tiến độ của từng độ khó
        progEasy = findViewById(R.id.progEasy);
        progNormal = findViewById(R.id.progNormal);
        progHard = findViewById(R.id.progHard);
        progVeryHard = findViewById(R.id.progVeryHard);
        progPro = findViewById(R.id.progPro);
        progLegend = findViewById(R.id.progLegend);
        progNightmare = findViewById(R.id.progNightmare);

        loadProgress();

        // Gán sự kiện mở màn LevelSelect
        findViewById(R.id.btnEasy).setOnClickListener(v -> openLevels(2));
        findViewById(R.id.btnNormal).setOnClickListener(v -> openLevels(3));
        findViewById(R.id.btnHard).setOnClickListener(v -> openLevels(4));
        findViewById(R.id.btnVeryHard).setOnClickListener(v -> openLevels(5));
        findViewById(R.id.btnPro).setOnClickListener(v -> openLevels(6));
        findViewById(R.id.btnLegend).setOnClickListener(v -> openLevels(7));
        findViewById(R.id.btnNightmare).setOnClickListener(v -> openLevels(8));

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
    }

    // Khi quay lại màn này → tự cập nhật tiến độ
    @Override
    protected void onResume() {
        super.onResume();
        loadProgress();
        UserUsageTracker.onScreenOpen(this, "DifficultySelectActivity");
    }


    @Override
    protected void onPause() {
        super.onPause();
        UserUsageTracker.onScreenClose(this, "DifficultySelectActivity");
    }

    //  Mở màn chọn ải tương ứng với độ khó
    private void openLevels(int grid) {
        Intent i = new Intent(this, LevelSelectActivity.class);
        i.putExtra("gridSize", grid);
        startActivity(i);
    }

    //  Load tiến độ cho từng độ khó từ SharedPreferences
    private void loadProgress() {
        SharedPreferences p = getSharedPreferences("Progress", MODE_PRIVATE);

        progEasy.setText(p.getInt("progress_2", 0) + "/6");
        progNormal.setText(p.getInt("progress_3", 0) + "/6");
        progHard.setText(p.getInt("progress_4", 0) + "/6");
        progVeryHard.setText(p.getInt("progress_5", 0) + "/6");
        progPro.setText(p.getInt("progress_6", 0) + "/6");
        progLegend.setText(p.getInt("progress_7", 0) + "/6");
        progNightmare.setText(p.getInt("progress_8", 0) + "/6");
    }

}
