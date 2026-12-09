package com.example.puzzlegame;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class BestRecordActivity extends AppCompatActivity {

    TextView[] rows = new TextView[6];
    Button Back;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_best_record);

        // Nút quay lại
        Back = findViewById(R.id.Back);
        Back.setOnClickListener(v -> finish());

        // Các textview chứa dữ liệu từng ải
        int[] rowIds = {
                R.id.r1, R.id.r2, R.id.r3,
                R.id.r4, R.id.r5, R.id.r6
        };

        for (int i = 0; i < 6; i++) {
            rows[i] = findViewById(rowIds[i]);
        }

        // Lưu dữ liệu best time
        SharedPreferences pref = getSharedPreferences("BestTimes", MODE_PRIVATE);

        // Các chế độ grid
        int[] grids = {2, 3, 4, 5, 6, 7, 8};

        // Đổ dữ liệu vào từng ải
        for (int level = 1; level <= 6; level++) {

            StringBuilder sb = new StringBuilder();

            for (int g : grids) {
                int t = pref.getInt(
                        "best_time_level_" + level + "_grid_" + g,
                        Integer.MAX_VALUE
                );

                if (t == Integer.MAX_VALUE) {
                    sb.append(g).append("x").append(g).append(": -\n");
                } else {
                    sb.append(g).append("x").append(g)
                            .append(": ")
                            .append(String.format("%02d:%02d", t / 60, t % 60))
                            .append("\n");
                }
            }

            rows[level - 1].setText(sb.toString());
        }
    }
}
