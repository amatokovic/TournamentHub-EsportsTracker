CREATE TABLE IF NOT EXISTS tournament (
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    name        VARCHAR(100) NOT NULL UNIQUE,
    game        VARCHAR(80)  NOT NULL,
    start_date  DATE,
    end_date    DATE,
    prize_pool  DOUBLE,
    max_teams   INT,
    status      VARCHAR(20)
    );

CREATE TABLE IF NOT EXISTS team (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    tournament_id   BIGINT,
    name            VARCHAR(100),
    tag             VARCHAR(10),
    elo_rating      INT DEFAULT 1000,
    wins            INT DEFAULT 0,
    losses          INT DEFAULT 0,
    FOREIGN KEY (tournament_id) REFERENCES tournament(id)
    );

CREATE TABLE IF NOT EXISTS player (
    id              BIGINT AUTO_INCREMENT PRIMARY KEY,
    team_id         BIGINT NOT NULL,
    username        VARCHAR(50) NOT NULL,
    role            VARCHAR(30),
    country         VARCHAR(60),
    FOREIGN KEY (team_id) REFERENCES team(id)
    );

CREATE TABLE IF NOT EXISTS app_user (
    id         BIGINT AUTO_INCREMENT PRIMARY KEY,
    username   VARCHAR(50)  NOT NULL UNIQUE,
    password   VARCHAR(255) NOT NULL,
    first_name VARCHAR(50),
    last_name  VARCHAR(50)
);

CREATE TABLE IF NOT EXISTS authority (
    id   BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE IF NOT EXISTS user_authority (
    user_id      BIGINT NOT NULL,
    authority_id BIGINT NOT NULL,
    PRIMARY KEY (user_id, authority_id),
    FOREIGN KEY (user_id)      REFERENCES app_user(id),
    FOREIGN KEY (authority_id) REFERENCES authority(id)
);

CREATE TABLE IF NOT EXISTS announcement (
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    title         VARCHAR(200) NOT NULL,
    content       VARCHAR(500),
    posted_date   DATE,
    tournament_id BIGINT NOT NULL,
    FOREIGN KEY (tournament_id) REFERENCES tournament(id)
);


CREATE TABLE IF NOT EXISTS match (
                                     id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                     tournament_id BIGINT NOT NULL,
                                     team1_id BIGINT NOT NULL,
                                     team2_id BIGINT NOT NULL,
                                     scheduled_at TIMESTAMP NOT NULL,
                                     score1 INT,
                                     score2 INT,
                                     FOREIGN KEY (tournament_id) REFERENCES tournament(id),
                                     FOREIGN KEY (team1_id) REFERENCES team(id),
                                     FOREIGN KEY (team2_id) REFERENCES team(id)
);
