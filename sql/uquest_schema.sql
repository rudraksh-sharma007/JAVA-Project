CREATE DATABASE IF NOT EXISTS uquest;
USE uquest;

CREATE TABLE IF NOT EXISTS students (
    roll_no VARCHAR(30) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    course VARCHAR(80) NOT NULL,
    email VARCHAR(120) NOT NULL UNIQUE,
    semester INT NOT NULL,
    xp INT NOT NULL DEFAULT 0
);

CREATE TABLE IF NOT EXISTS quests (
    quest_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    xp INT NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS rewards (
    reward_id INT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    xp_cost INT NOT NULL,
    active BOOLEAN NOT NULL DEFAULT TRUE
);

CREATE TABLE IF NOT EXISTS quest_completions (
    completion_id INT AUTO_INCREMENT PRIMARY KEY,
    roll_no VARCHAR(30) NOT NULL,
    quest_id INT NOT NULL,
    xp_earned INT NOT NULL,
    completed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE (roll_no, quest_id),
    FOREIGN KEY (roll_no) REFERENCES students(roll_no),
    FOREIGN KEY (quest_id) REFERENCES quests(quest_id)
);

CREATE TABLE IF NOT EXISTS reward_redemptions (
    redemption_id INT AUTO_INCREMENT PRIMARY KEY,
    roll_no VARCHAR(30) NOT NULL,
    reward_id INT NOT NULL,
    xp_spent INT NOT NULL,
    redeemed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (roll_no) REFERENCES students(roll_no),
    FOREIGN KEY (reward_id) REFERENCES rewards(reward_id)
);

-- Insert starter data only when these IDs do not already exist.
INSERT IGNORE INTO quests(quest_id, name, description, xp) VALUES
(1, 'Code Challenge', 'Solve a programming problem', 500),
(2, 'Library Explorer', 'Visit the university library', 300),
(3, 'Green Campus', 'Join an environmental activity', 400),
(4, 'Campus Event', 'Attend a university event', 350);

INSERT IGNORE INTO rewards(reward_id, name, xp_cost) VALUES
(1, 'Coffee Voucher', 1000),
(2, 'Food Voucher', 2500),
(3, 'Campus Event Pass', 3000),
(4, 'Achievement Certificate', 6000);

-- ==========================================
-- UQUEST DBMS PROJECT - OUTPUT QUERIES
-- ==========================================

USE uquest;


-- 1. DISPLAY DATABASE TABLES

SHOW TABLES;


-- 2. DISPLAY ALL STUDENTS

SELECT * FROM students;


-- 3. DISPLAY ALL QUESTS

SELECT * FROM quests;


-- 4. DISPLAY ALL REWARDS

SELECT * FROM rewards;


-- 5. UPDATE QUEST XP

UPDATE quests
SET xp = 800
WHERE quest_id = 1;

SELECT * FROM quests;


-- 6. STUDENT AND QUEST DETAILS USING JOIN

SELECT
    s.roll_no,
    s.name,
    q.name AS quest_name,
    qc.xp_earned,
    qc.completed_at
FROM students s
INNER JOIN quest_completions qc
    ON s.roll_no = qc.roll_no
INNER JOIN quests q
    ON qc.quest_id = q.quest_id;


-- 7. STUDENT LEADERBOARD

SELECT
    roll_no,
    name,
    xp
FROM students
ORDER BY xp DESC;


-- 8. REWARD REDEMPTION DETAILS USING JOIN

SELECT
    s.roll_no,
    s.name,
    r.name AS reward_name,
    rr.xp_spent,
    rr.redeemed_at
FROM students s
INNER JOIN reward_redemptions rr
    ON s.roll_no = rr.roll_no
INNER JOIN rewards r
    ON rr.reward_id = r.reward_id;


-- 9. UPDATE STUDENT SEMESTER

-- Replace the roll number with an actual one.

UPDATE students
SET semester = 4
WHERE roll_no = '2510990025';

SELECT * FROM students
WHERE roll_no = '2510990025';


-- ==========================================
-- END OF UQUEST DBMS QUERIES
-- ==========================================
