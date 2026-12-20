INSERT INTO movie (title, genre, duration_min) VALUES
 ('Inception', 'Sci-Fi', 148),
 ('The Godfather', 'Crime', 175),
 ('Spirited Away', 'Animation', 125);

INSERT INTO screening (movie_id, start_time, price, capacity) VALUES
 (1, DATEADD('DAY', 1, CURRENT_TIMESTAMP), 8.00, 50),
 (1, DATEADD('DAY', 2, CURRENT_TIMESTAMP), 8.00, 50),
 (2, DATEADD('DAY', 1, CURRENT_TIMESTAMP), 7.50, 30),
 (3, DATEADD('DAY', 3, CURRENT_TIMESTAMP), 6.50, 2);
