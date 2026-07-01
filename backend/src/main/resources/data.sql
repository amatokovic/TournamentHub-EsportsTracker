INSERT INTO tournament (name, game, start_date, end_date, prize_pool, max_teams, status)
VALUES ('EU Masters Spring 2025', 'League of Legends', '2025-03-10', '2025-04-20', 50000.0, 16, 'ONGOING');

INSERT INTO tournament (name, game, start_date, end_date, prize_pool, max_teams, status)
VALUES ('Valorant Champions Tour 2025', 'Valorant', '2025-06-01', '2025-07-15', 200000.0, 32, 'UPCOMING');

INSERT INTO tournament (name, game, start_date, end_date, prize_pool, max_teams, status)
VALUES ('CS2 Major Prague', 'Counter-Strike 2', '2025-01-05', '2025-01-25', 1250000.0, 24, 'FINISHED');


INSERT INTO team (tournament_id, name, tag, elo_rating, wins, losses)
VALUES (1, 'Team Vitality', 'VIT', 1450, 8, 2);

INSERT INTO team (tournament_id, name, tag, elo_rating, wins, losses)
VALUES (1, 'Fnatic', 'FNC', 1380, 6, 4);

INSERT INTO team (tournament_id, name, tag, elo_rating, wins, losses)
VALUES (2, 'Cloud9', 'C9', 1520, 10, 1);

INSERT INTO team (tournament_id, name, tag, elo_rating, wins, losses)
VALUES (2, 'G2 Esports', 'G2', 1480, 9, 3);

INSERT INTO team (tournament_id, name, tag, elo_rating, wins, losses)
VALUES (3, 'Natus Vincere', 'NAVI', 1600, 12, 2);

INSERT INTO team (tournament_id, name, tag, elo_rating, wins, losses)
VALUES (3, 'FaZe Clan', 'FAZE', 1550, 11, 4);


INSERT INTO player (team_id, username, role, country)
VALUES (1, 's1mple', 'AWPer', 'Ukraine');

INSERT INTO player (team_id, username, role, country)
VALUES (1, 'NiKo', 'Rifler', 'Bosnia');

INSERT INTO player (team_id, username, role, country)
VALUES (2, 'Faker', 'Mid', 'South Korea');

INSERT INTO player (team_id, username, role, country)
VALUES (2, 'Caps', 'Mid', 'Denmark');


INSERT INTO authority (name) VALUES ('ROLE_ADMIN');
INSERT INTO authority (name) VALUES ('ROLE_USER');
INSERT INTO authority (name) VALUES ('ROLE_GUEST');

INSERT INTO app_user (username, password, first_name, last_name)
VALUES ('admin', '$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW', 'Admin', 'Adminić');

INSERT INTO app_user (username, password, first_name, last_name)
VALUES ('user', '$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW', 'Regular', 'Korisnik');

INSERT INTO app_user (username, password, first_name, last_name)
VALUES ('guest', '$2a$10$GRLdNijSQMUvl/au9ofL.eDwmoohzzS7.rmNSJZ.0FxO/BTk76klW', 'Guest', 'Korisnik');

INSERT INTO user_authority (user_id, authority_id) VALUES (1, 1);
INSERT INTO user_authority (user_id, authority_id) VALUES (1, 2);
INSERT INTO user_authority (user_id, authority_id) VALUES (2, 2);
INSERT INTO user_authority (user_id, authority_id) VALUES (3, 3);


INSERT INTO announcement (title, content, posted_date, tournament_id)
VALUES ('Raspored mečeva objavljen', 'Pogledajte raspored na službenoj stranici.', '2025-03-01', 1);

INSERT INTO announcement (title, content, posted_date, tournament_id)
VALUES ('Prijave otvorene', 'Prijave za turnir su otvorene do 1. lipnja.', '2025-04-01', 2);

INSERT INTO announcement (title, content, posted_date, tournament_id)
VALUES ('Pobjednik proglašen', 'Čestitamo pobjedniku turnira!', '2025-01-26', 3);

