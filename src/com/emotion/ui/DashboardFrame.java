package com.emotion.ui;

import com.emotion.dao.MusicDAO;
import com.emotion.dao.WellnessDAO;
import com.emotion.util.MusicPlayer;
import com.emotion.util.PythonConnector;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class DashboardFrame extends JFrame {
    private JLabel emotionLabel;
    private String currentEmotion = "None";
    private JButton detectButton, musicButton, tipButton;

    public DashboardFrame() {
        setTitle("Emotion-Aware Music & Wellness Companion");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // center window
        setLayout(new BorderLayout(10, 10));

        // Header
        JLabel title = new JLabel("Emotion Detection Dashboard", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        // Center - Emotion label
        emotionLabel = new JLabel("Detected Emotion: None", SwingConstants.CENTER);
        emotionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        add(emotionLabel, BorderLayout.CENTER);

        // Bottom - Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(3, 1, 10, 10));

        detectButton = new JButton("🎥 Detect Emotion");
        detectButton.addActionListener(this::detectEmotion);

        musicButton = new JButton("🎵 Play Music");
        musicButton.addActionListener(this::playMusic);

        tipButton = new JButton("💡 Show Tip");
        tipButton.addActionListener(this::showTip);

        buttonPanel.add(detectButton);
        buttonPanel.add(musicButton);
        buttonPanel.add(tipButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    // --------------------------------------------
    // 🧠 Non-blocking emotion detection
    // --------------------------------------------
    private void detectEmotion(ActionEvent e) {
        emotionLabel.setText("🎥 Detecting emotion... Please wait");
        detectButton.setEnabled(false);

        // Run Python in a background thread to keep UI responsive
        new Thread(() -> {
            String emotion = PythonConnector.detectEmotion();
            SwingUtilities.invokeLater(() -> {
                currentEmotion = emotion;
                emotionLabel.setText("Detected Emotion: " + currentEmotion);
                detectButton.setEnabled(true);
            });
        }).start();
    }

    // --------------------------------------------
    // 🎵 Play Music
    // --------------------------------------------
    private void playMusic(ActionEvent e) {
        if (currentEmotion.equals("None") || currentEmotion.equals("Unknown")) {
            JOptionPane.showMessageDialog(this, "Please detect an emotion first!");
            return;
        }

        String path = MusicDAO.getMusicPath(currentEmotion);
        if (path != null) {
            JOptionPane.showMessageDialog(this, "Playing: " + path);
            MusicPlayer.play(path);
        } else {
            JOptionPane.showMessageDialog(this, "No song found for " + currentEmotion);
        }
    }

    // --------------------------------------------
    // 💡 Show Wellness Tip
    // --------------------------------------------
    private void showTip(ActionEvent e) {
        if (currentEmotion.equals("None") || currentEmotion.equals("Unknown")) {
            JOptionPane.showMessageDialog(this, "Please detect an emotion first!");
            return;
        }

        String tip = WellnessDAO.getTip(currentEmotion);
        JOptionPane.showMessageDialog(this, tip, "Wellness Tip", JOptionPane.INFORMATION_MESSAGE);
    }
}
