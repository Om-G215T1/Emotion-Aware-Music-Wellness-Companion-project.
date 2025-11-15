package com.emotion.util;

import javax.swing.*;
import java.util.HashMap;
import java.util.Map;

public class TipDisplayer {
    private static final Map<String, String> tips = new HashMap<>();

    static {
        tips.put("Happy", "Keep spreading joy! 🌞");
        tips.put("Sad", "Take a deep breath. Better days are coming. 🌈");
        tips.put("Angry", "Pause. Inhale calm, exhale anger. 🧘");
        tips.put("Neutral", "Stay grounded and balanced. 🌿");
    }

    public static void showTip(String mood) {
        String tip = tips.getOrDefault(mood, "Stay positive!");
        JOptionPane.showMessageDialog(null, tip, "Wellness Tip", JOptionPane.INFORMATION_MESSAGE);
    }
}
