CREATE DATABASE emotion_music;
USE emotion_music;

CREATE TABLE music_library (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(100),
    artist VARCHAR(100),
    mood VARCHAR(30),
    file_path VARCHAR(255)
);

CREATE TABLE wellness_tips (
    id INT AUTO_INCREMENT PRIMARY KEY,
    mood VARCHAR(30),
    tip TEXT
);

INSERT INTO music_library (title, artist, mood, file_path) VALUES
('Oh ho ho ho', 'Sukhbir', 'Happy', 'music/happy1.mp3'),
('Kahan tum chale gaye', 'Jagjit Singh', 'Sad', 'music/calm1.mp3'),
('Jee karda', 'Divya kumar', 'Angry', 'music/angry1.mp3');

INSERT INTO wellness_tips (mood, tip) VALUES
('Happy', 'Keep smiling! Happiness is contagious.'),
('Sad', 'Take a deep breath, relax, and listen to calm music.'),
('Angry', 'Cool down — take a walk and breathe deeply.');
