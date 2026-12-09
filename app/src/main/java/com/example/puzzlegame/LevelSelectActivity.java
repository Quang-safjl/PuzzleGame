package com.example.puzzlegame;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LevelSelectActivity extends AppCompatActivity {

    private int gridSize;

    Button btn1, btn2, btn3, btn4, btn5, btn6;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_level_select);

        gridSize = getIntent().getIntExtra("gridSize", 3);

        btn1 = findViewById(R.id.btnLevel1);
        btn2 = findViewById(R.id.btnLevel2);
        btn3 = findViewById(R.id.btnLevel3);
        btn4 = findViewById(R.id.btnLevel4);
        btn5 = findViewById(R.id.btnLevel5);
        btn6 = findViewById(R.id.btnLevel6);

        Button btnBack = findViewById(R.id.btnBack);

        btn1.setOnClickListener(v -> openLevel(1));
        btn2.setOnClickListener(v -> openLevel(2));
        btn3.setOnClickListener(v -> openLevel(3));
        btn4.setOnClickListener(v -> openLevel(4));
        btn5.setOnClickListener(v -> openLevel(5));
        btn6.setOnClickListener(v -> openLevel(6));

        btnBack.setOnClickListener(v -> finish());
    }


    @Override
    protected void onPause() {
        super.onPause();
        UserUsageTracker.onScreenClose(this, "LevelSelectActivity");
    }

    @Override
    protected void onResume() {
        super.onResume();
        updateCompletedStatus();
        UserUsageTracker.onScreenOpen(this, "LevelSelectActivity");
    }

    private void updateCompletedStatus() {
        SharedPreferences pref = getSharedPreferences("Progress", MODE_PRIVATE);

        updateButton(btn1, pref.getBoolean("done_" + gridSize + "_1", false));
        updateButton(btn2, pref.getBoolean("done_" + gridSize + "_2", false));
        updateButton(btn3, pref.getBoolean("done_" + gridSize + "_3", false));
        updateButton(btn4, pref.getBoolean("done_" + gridSize + "_4", false));
        updateButton(btn5, pref.getBoolean("done_" + gridSize + "_5", false));
        updateButton(btn6, pref.getBoolean("done_" + gridSize + "_6", false));
    }

    private void updateButton(Button button, boolean done) {
        // lưu lại text gốc 1 lần
        if (button.getTag() == null) {
            button.setTag(button.getText().toString());
        }

        button.setText(button.getTag().toString()); // luôn giữ text gốc

        if (done) {
            // Gắn icon vào cuối
            button.setCompoundDrawablesWithIntrinsicBounds(
                    0, 0, R.drawable.ic_badge_done, 0
            );
        } else {
            // Xóa icon
            button.setCompoundDrawablesWithIntrinsicBounds(
                    0, 0, 0, 0
            );
        }
    }

    private void openLevel(int level) {
        Intent i = new Intent(this, GameActivity.class);
        i.putExtra("gridSize", gridSize);
        i.putExtra("level", level);
        startActivity(i);
    }

}
