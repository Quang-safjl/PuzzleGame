package com.example.puzzlegame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnPlay, btnRecord;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnPlay = findViewById(R.id.btnPlay);
        btnRecord = findViewById(R.id.btnRecord);

        // Mở màn hình chọn độ khó
        btnPlay.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, DifficultySelectActivity.class);
            startActivity(intent);
        });

        // Màn thành tích
        btnRecord.setOnClickListener(v -> {
            Intent i = new Intent(MainActivity.this, BestRecordActivity.class);
            startActivity(i);
        });
        Button btnUsage = findViewById(R.id.btnUsage);
        btnUsage.setOnClickListener(v -> {
            startActivity(new Intent(MainActivity.this, UserUsageActivity.class));
        });


    }
    @Override
    protected void onResume() {
        super.onResume();
        UserUsageTracker.onScreenOpen(this, "MainActivity");
    }

    @Override
    protected void onPause() {
        super.onPause();
        UserUsageTracker.onScreenClose(this, "MainActivity");
    }

}
