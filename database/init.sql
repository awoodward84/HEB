

CREATE TABLE Players (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    handicap DECIMAL(3,1) CHECK (handicap >= -10 AND handicap <= 36),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE Courses (
    id SERIAL PRIMARY KEY,
    name VARCHAR(150) NOT NULL,
    city VARCHAR(100) NOT NULL,
    state VARCHAR(50) NOT NULL,
    par INT NOT NULL CHECK (par > 0),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT unique_course UNIQUE (name, city, state)
);

CREATE TABLE Scores (
    id SERIAL PRIMARY KEY,
    player_id INT NOT NULL REFERENCES Players(id) ON DELETE CASCADE,
    course_id INT NOT NULL REFERENCES Courses(id) ON DELETE CASCADE,
    score INT NOT NULL CHECK (score > 0),
    played_on DATE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
-- Faster look up for find by name query
CREATE INDEX idx_players_name ON Players(name);

-- Faster lookup for coures when uploading csv file
CREATE INDEX idx_courses_name_city_state ON Courses(name, city, state);
