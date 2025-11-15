package com.emotion.util;

import javafx.embed.swing.JFXPanel;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class MusicPlayer {
    static { new JFXPanel(); } // Initialize JavaFX toolkit

    public static void play(String filePath) {
        try {
            Media media = new Media(new File(filePath).toURI().toString());
            MediaPlayer player = new MediaPlayer(media);
            player.play();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
