# --------------------------------------------------
# Real-time Emotion Detection (Multi-Face + Color Feedback + Confidence)
# --------------------------------------------------

import cv2
import numpy as np
import time
import os
import sys
from tensorflow.keras.models import load_model

# -----------------------------
# Load Trained Model
# -----------------------------
base_dir = os.path.dirname(__file__)
model_path = os.path.join(base_dir, 'best_emotion_model.h5')

print("Loading model from:", model_path)
model = load_model(model_path)
print("Model loaded successfully")

emotion_labels = ['Angry', 'Disgust', 'Fear', 'Happy', 'Neutral', 'Sad', 'Surprise']

# Emotion → Color mapping (BGR format for OpenCV)
emotion_colors = {
    'Angry': (0, 0, 255),       # Red
    'Disgust': (0, 128, 0),     # Dark Green
    'Fear': (128, 0, 128),      # Purple
    'Happy': (0, 255, 0),       # Green
    'Neutral': (255, 255, 255), # White
    'Sad': (255, 0, 0),         # Blue
    'Surprise': (0, 255, 255)   # Yellow
}

# Load face detector
face_classifier = cv2.CascadeClassifier(cv2.data.haarcascades + 'haarcascade_frontalface_default.xml')

# -----------------------------
# Start Webcam
# -----------------------------
cap = cv2.VideoCapture(0)
if not cap.isOpened():
    print("Error: Could not access webcam.")
    sys.stdout.flush()
    sys.exit()

print(" Press 'q' to quit the webcam window.")
prev_time = 0
last_detected_emotion = "None"

while True:
    ret, frame = cap.read()
    if not ret:
        break

    frame = cv2.flip(frame, 1)
    gray = cv2.cvtColor(frame, cv2.COLOR_BGR2GRAY)
    faces = face_classifier.detectMultiScale(gray, 1.3, 5)

    for (x, y, w, h) in faces:
        roi_gray = gray[y:y+h, x:x+w]
        roi_gray = cv2.resize(roi_gray, (48, 48))
        roi = roi_gray.astype('float32') / 255.0
        roi = np.expand_dims(roi, axis=(0, -1))

        # Predict emotion
        prediction = model.predict(roi, verbose=0)
        emotion_index = np.argmax(prediction)
        label = emotion_labels[emotion_index]
        confidence = np.max(prediction) * 100
        last_detected_emotion = label

        color = emotion_colors.get(label, (255, 255, 255))
        cv2.rectangle(frame, (x, y), (x+w, y+h), color, 3)
        cv2.putText(frame, f"{label} ({confidence:.1f}%)", (x, y-10),
                    cv2.FONT_HERSHEY_SIMPLEX, 0.8, color, 2)

    if len(faces) == 0:
        cv2.putText(frame, "No face detected", (20, 40),
                    cv2.FONT_HERSHEY_SIMPLEX, 0.8, (0, 0, 255), 2)
        last_detected_emotion = "None"

    curr_time = time.time()
    fps = 1 / (curr_time - prev_time) if prev_time else 0
    prev_time = curr_time
    cv2.putText(frame, f"FPS: {int(fps)}", (10, 30),
                cv2.FONT_HERSHEY_SIMPLEX, 0.7, (0, 255, 0), 2)

    cv2.imshow("Emotion Detection - Multi-Face Colored", frame)

    # Exit on 'q'
    if cv2.waitKey(1) & 0xFF == ord('q'):
        break

# -----------------------------
# Cleanup
# -----------------------------
cap.release()
cv2.destroyAllWindows()

# Print the final detected emotion for Java
print(f"Detected Emotion: {last_detected_emotion}")
sys.stdout.flush()

print("Webcam closed successfully.")
