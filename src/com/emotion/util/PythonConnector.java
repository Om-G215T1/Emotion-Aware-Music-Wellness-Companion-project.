package com.emotion.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

public class PythonConnector {
    public static String detectEmotion() {
        String emotion = "Unknown";
        try {
            // ✅ Ensure correct working directory (project root)
            ProcessBuilder pb = new ProcessBuilder("python", "python/realtime_emotion_detector.py");
            pb.directory(new File(System.getProperty("user.dir"))); // important!

            // ✅ Merge Python errors with output (so you can debug model issues)
            pb.redirectErrorStream(true);

            Process process = pb.start();

            // ✅ Read Python's live output
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            System.out.println("📡 Reading emotion from Python model...\n");

            while ((line = reader.readLine()) != null) {
                System.out.println("Python says: " + line);

                // ✅ Capture the final detected emotion
                if (line.contains("Detected Emotion:")) {
                    emotion = line.replace("Detected Emotion:", "").trim();
                    System.out.println("✅ Emotion captured: " + emotion);
                }
            }

            // ✅ Wait for Python to finish execution
            int exitCode = process.waitFor();
            System.out.println("Python process exited with code: " + exitCode);

        } catch (Exception ex) {
            ex.printStackTrace();
        }

        return emotion;
    }
}
