package com.emotion.model;

public class WellnessTip {
    private int id;
    private String mood;
    private String tip;

    public WellnessTip(int id, String mood, String tip) {
        this.id = id;
        this.mood = mood;
        this.tip = tip;
    }

    public String getMood() { return mood; }
    public String getTip() { return tip; }
}
