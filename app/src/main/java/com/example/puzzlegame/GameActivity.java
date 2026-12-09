package com.example.puzzlegame;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.Button;
import android.widget.GridLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GameActivity extends AppCompatActivity {

    private GridLayout gridLayout;
    private int gridSize = 3;               // 3x3 mặc định
    private int imageResId = R.drawable.pic1; // mặc định là pic1
    private List<Tile> tiles;               // model tiles (null bmp = empty)
    private List<ImageView> imageViews;
    private int emptyIndex;                 // vị trí ô trống
    private Random rnd = new Random();

    private TextView tvTimer;
    private ImageView imgPreview;

    private Button btnPause, btnBack;
    private boolean paused = false;
    private Handler handler = new Handler();
    private int seconds = 0;

    private Runnable timerRunnable = new Runnable() {
        @Override
        public void run() {
            if (!paused) {
                seconds++;
                int m = seconds / 60;
                int s = seconds % 60;
                tvTimer.setText(String.format("%02d:%02d", m, s));
            }
            handler.postDelayed(this, 1000);
        }
    };

    private static class Tile {
        Bitmap bmp;        // null -> empty tile
        int originalIndex; // index trong trạng thái đúng
        Tile(Bitmap b, int idx) { bmp = b; originalIndex = idx; }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);


        // Nhận dữ liệu từ màn hình chọn ải
        int passedGrid = getIntent().getIntExtra("gridSize", -1);
        if (passedGrid >= 2 && passedGrid <= 10) {
            gridSize = passedGrid;
        }

        int level = getIntent().getIntExtra("level", 1); // nhận level
        imageResId = getImageResForLevel(level); // lấy ảnh theo level
        TextView tvLevelTitle = findViewById(R.id.tvLevelTitle);
        tvLevelTitle.setText("Ải " + level);

        gridLayout = findViewById(R.id.gridLayout);
        tvTimer = findViewById(R.id.tvTimer);
        btnPause = findViewById(R.id.btnPause);
        btnBack = findViewById(R.id.btnBack);
        imgPreview = findViewById(R.id.imgPreview);

// Hiển thị ảnh preview từ resource imageResId
        Bitmap preview = BitmapFactory.decodeResource(getResources(), imageResId);
        imgPreview.setImageBitmap(preview);


        gridLayout.setColumnCount(gridSize);
        gridLayout.setRowCount(gridSize);

        prepareTiles();            // cắt ảnh, tạo tiles model
        shuffleByLegalMoves(200);  // shuffle bằng các nước hợp lệ
        renderGrid();              // hiển thị

        handler.post(timerRunnable);

        btnPause.setOnClickListener(v -> {
            paused = !paused;
            btnPause.setText(paused ? "Tiếp tục" : "Tạm dừng");
        });

        btnBack.setOnClickListener(v -> {
            handler.removeCallbacks(timerRunnable);
            finish();
        });
    }

    // Lấy ảnh nền tương ứng với level
    private int getImageResForLevel(int level) {
        switch (level) {
            case 1: return R.drawable.pic1;
            case 2: return R.drawable.pic2;
            case 3: return R.drawable.pic3;
            case 4: return R.drawable.pic4;
            case 5: return R.drawable.pic5;
            case 6: return R.drawable.pic6;
            default: return R.drawable.pic1;
        }
    }
    // Cắt ảnh
    private void prepareTiles() {
        Bitmap full = BitmapFactory.decodeResource(getResources(), imageResId);


        int target = getTargetImageSizePx();
        full = Bitmap.createScaledBitmap(full, target, target, true);

        tiles = new ArrayList<>();
        int pieceW = target / gridSize;
        int pieceH = pieceW;
        int idx = 0;
        for (int r = 0; r < gridSize; r++) {
            for (int c = 0; c < gridSize; c++) {
                //
                Bitmap piece = Bitmap.createBitmap(full, c * pieceW, r * pieceH, pieceW, pieceH);
                tiles.add(new Tile(piece, idx));
                idx++;
            }
        }
        // Ô trống là ô cuối
        Tile last = tiles.get(tiles.size() - 1);
        tiles.set(tiles.size() - 1, new Tile(null, last.originalIndex));
        emptyIndex = tiles.size() - 1;
    }

    private int getTargetImageSizePx() {
        DisplayMetrics dm = getResources().getDisplayMetrics();
        int width = dm.widthPixels;
        int target = (int) (width * 0.9);
        int cell = target / gridSize;
        return cell * gridSize;
    }
    // Xáo anh
    private void shuffleByLegalMoves(int moves) {
        for (int i = 0; i < moves; i++) {
            List<Integer> adj = getAdjacentIndices(emptyIndex);
            int pick = adj.get(rnd.nextInt(adj.size()));
            Tile t = tiles.get(pick);
            tiles.set(emptyIndex, t);
            tiles.set(pick, new Tile(null, tiles.get(pick).originalIndex));
            emptyIndex = pick;
        }
    }

    private List<Integer> getAdjacentIndices(int idx) {
        List<Integer> res = new ArrayList<>();
        int row = idx / gridSize;
        int col = idx % gridSize;
        if (row > 0) res.add((row - 1) * gridSize + col);
        if (row < gridSize - 1) res.add((row + 1) * gridSize + col);
        if (col > 0) res.add(row * gridSize + (col - 1));
        if (col < gridSize - 1) res.add(row * gridSize + (col + 1));
        return res;
    }

    private void renderGrid() {
        gridLayout.removeAllViews();
        imageViews = new ArrayList<>();
        int totalPx = getTargetImageSizePx();
        int cell = totalPx / gridSize;

        for (int i = 0; i < tiles.size(); i++) {
            ImageView iv = new ImageView(this);
            GridLayout.LayoutParams lp = new GridLayout.LayoutParams();
            lp.width = cell;
            lp.height = cell;
            lp.setMargins(2,2,2,2);
            iv.setLayoutParams(lp);
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);

            Tile t = tiles.get(i);
            if (t != null && t.bmp != null) {
                iv.setImageBitmap(t.bmp);
                iv.setBackgroundColor(0x00000000);
            } else {
                iv.setImageDrawable(null);
                iv.setBackgroundColor(0xFFE0E0E0);
                emptyIndex = i;
            }

            final int idx = i;
            iv.setOnClickListener(v -> onTileClicked(idx));
            imageViews.add(iv);
            gridLayout.addView(iv);
        }
    }
    // xử lí sự kiến bấm ảnh cạnh ô trống
    private void onTileClicked(int idx) {
        if (paused) return;
        if (!isAdjacent(idx, emptyIndex)) return;

        Tile clicked = tiles.get(idx);
        tiles.set(emptyIndex, clicked);
        tiles.set(idx, new Tile(null, tiles.get(idx).originalIndex));
        int prevEmpty = emptyIndex;
        emptyIndex = idx;

        updateImageViewAt(prevEmpty);
        updateImageViewAt(emptyIndex);
// kiểm tra thắng game
        if (isSolved()) {
            handler.removeCallbacks(timerRunnable);
            Intent it = new Intent(this, WinActivity.class);
            it.putExtra("time", seconds);
            it.putExtra("level", getIntent().getIntExtra("level", 1));
            it.putExtra("gridSize", gridSize);
            startActivity(it);
            finish();
        }
    }

    private void updateImageViewAt(int pos) {
        if (pos < 0 || pos >= imageViews.size()) return;
        ImageView iv = imageViews.get(pos);
        Tile t = tiles.get(pos);
        if (t != null && t.bmp != null) {
            iv.setImageBitmap(t.bmp);
            iv.setBackgroundColor(0x00000000);
        } else {
            iv.setImageDrawable(null);
            iv.setBackgroundColor(0xFFE0E0E0);
        }
    }

    private boolean isAdjacent(int a, int b) {
        int r1 = a / gridSize, c1 = a % gridSize;
        int r2 = b / gridSize, c2 = b % gridSize;
        return Math.abs(r1 - r2) + Math.abs(c1 - c2) == 1;
    }

    private boolean isSolved() {
        for (int i = 0; i < tiles.size(); i++) {
            Tile t = tiles.get(i);
            if (i == tiles.size() - 1) {
                if (t != null && t.bmp != null) return false;
            } else {
                if (t == null || t.originalIndex != i) return false;
            }
        }
        return true;
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(timerRunnable);
        if (tiles != null) {
            for (Tile t : tiles) {
                if (t != null && t.bmp != null && !t.bmp.isRecycled()) {
                    t.bmp.recycle();
                }
            }
        }
    }
    @Override
    protected void onResume() {
        super.onResume();
        UserUsageTracker.onScreenOpen(this, "GameActivity");
    }

    @Override
    protected void onPause() {
        super.onPause();
        UserUsageTracker.onScreenClose(this, "GameActivity");
    }

}
