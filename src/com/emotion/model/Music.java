package com.emotion.model;

public class Music {
    private int id;
    private String title;
    private String artist;
    private String mood;
    private String filePath;

    public Music(int id, String title, String artist, String mood, String filePath) {
        this.id = id;
        this.title = title;
        this.artist = artist;
        this.mood = mood;
        this.filePath = filePath;
    }

    public String getTitle() { return title; }
    public String getArtist() { return artist; }
    public String getMood() { return mood; }
    public String getFilePath() { return filePath; }
}
