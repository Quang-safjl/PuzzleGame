package com.example.puzzlegame;

public class UserUsageModel {
    public String screenName;
    public int openCount;
    public long lastOpenTime;
    public long totalTime;

    public UserUsageModel(String screen, int count, long last, long total) {
        this.screenName = screen;
        this.openCount = count;
        this.lastOpenTime = last;
        this.totalTime = total;
    }
}
