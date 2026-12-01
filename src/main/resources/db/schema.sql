-- Схема базы данных фитнес-центра
-- Выполняется при первом развёртывании на production-сервере

CREATE TABLE IF NOT EXISTS members (
    id INT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL,
    personal_manager VARCHAR(255)
);

CREATE TABLE IF NOT EXISTS trainers (
    id INT PRIMARY KEY,
    full_name VARCHAR(255) NOT NULL,
    specialization VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS subscriptions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    member_id INT NOT NULL,
    type VARCHAR(50) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    visits_used INT DEFAULT 0,
    FOREIGN KEY (member_id) REFERENCES members(id)
);

CREATE TABLE IF NOT EXISTS workouts (
    id INT PRIMARY KEY AUTO_INCREMENT,
    type VARCHAR(255) NOT NULL,
    duration_minutes INT NOT NULL,
    difficulty VARCHAR(50) NOT NULL,
    trainer_id INT NOT NULL,
    day_of_week VARCHAR(50) NOT NULL,
    FOREIGN KEY (trainer_id) REFERENCES trainers(id)
);

CREATE TABLE IF NOT EXISTS visits (
    id INT PRIMARY KEY AUTO_INCREMENT,
    member_id INT NOT NULL,
    workout_id INT NOT NULL,
    visit_time TIMESTAMP NOT NULL,
    FOREIGN KEY (member_id) REFERENCES members(id),
    FOREIGN KEY (workout_id) REFERENCES workouts(id)
);