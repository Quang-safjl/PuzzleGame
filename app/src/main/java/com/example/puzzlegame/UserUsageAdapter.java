package com.example.puzzlegame;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class UserUsageAdapter extends RecyclerView.Adapter<UserUsageAdapter.ViewHolder> {

    private List<UserUsageModel> list;

    public UserUsageAdapter(List<UserUsageModel> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_usage, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        UserUsageModel m = list.get(position);

        h.txtScreenName.setText("Màn hình: " + m.screenName);
        h.txtCount.setText("Số lần mở: " + m.openCount);

        SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault());

        String last = m.lastOpenTime == 0
                ? "Chưa mở"
                : df.format(new Date(m.lastOpenTime));

        h.txtLastOpen.setText("Lần cuối: " + last);

        long sec = m.totalTime / 1000;
        h.txtTotalTime.setText("Tổng thời gian: " + sec + " giây");
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtScreenName, txtCount, txtLastOpen, txtTotalTime;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtScreenName = itemView.findViewById(R.id.txtScreenName);
            txtCount = itemView.findViewById(R.id.txtCount);
            txtLastOpen = itemView.findViewById(R.id.txtLastOpen);
            txtTotalTime = itemView.findViewById(R.id.txtTotalTime);

        }
    }
}
