
DELETE FROM screening;
DELETE FROM movie;
DELETE FROM room;
DELETE FROM cinema;

INSERT INTO CINEMA (ADDRESS, CITY, NAME, POSTAL_CODE) VALUES 
('Shearin Stroll', 'Sunset Valley', 'Voyeurs', '43100'),
('Beach Drive', 'Moonlight Falls', 'Yeux', '53203'),
('Clover Drive', 'Hidden Springs', 'Peeper', '23400');

INSERT INTO ROOM (CAPACITY, NAME, CINEMA_ID) VALUES 
(153, 'MocoLoco Hall', 1), (249, 'Gustave Hall', 1), (359, 'Maelle Hall', 1),
(462, 'Sciele Hall', 2), (157, 'Lune Hall', 2), (230, 'Pocco Hall', 2),
(145, 'Eren Hall', 3), (69, 'Mikasa Hall', 3), (90, 'Armin Hall', 3);

INSERT INTO movie (id, title, duration_minutes, genre, description, date, image_url)
VALUES 
(1, 'Howls Moving Castle', 119, 'Animacio', 'A young woman is cursed by a witch...', '2004-11-20', 'howls.jpg'),
(2, 'Maquia', 115, 'Animacio', 'A girl from a long-living race...', '2018-02-24', 'maquia.jpg'),
(3, 'Chainsawman Reze Arc', 90, 'Animacio', 'Adaptation of the Reze arc...', '2026-03-05', 'chainsaw.jpg'),
(4, 'Shin Chan Samba', 95, 'Animacio', 'Shin Chan goes on a adventure...', '2026-03-05', 'shinchan.jpg');
INSERT INTO screening (screening_date_time, price, movie_id, room_id) 
VALUES 
('2026-06-26T17:30', 8.00, 1, 1),
('2026-07-26T20:30', 9.00, 1, 1),
('2026-06-27T18:00', 8.50, 1, 2),
('2026-12-01T17:30', 8.50, 1, 1),

('2026-09-26T16:30', 7.50, 2, 2),
('2026-06-26T19:30', 8.50, 2, 2),
('2026-08-28T17:00', 8.00, 2, 3),
('2026-06-02T21:00', 9.50, 2, 2),

('2026-07-26T18:00', 8.50, 3, 3),
('2026-08-26T21:30', 9.50, 3, 3),
('2026-12-29T19:00', 9.00, 3, 1),
('2026-09-29T22:00', 10.00, 3, 1),

('2026-10-26T16:00', 7.50, 4, 3),
('2026-12-26T18:00', 8.00, 4, 2),
('2026-07-26T20:00', 8.50, 4, 1),
('2026-11-04T16:00', 7.00, 4, 3),
('2026-12-04T18:00', 7.50, 4, 2);

ALTER TABLE movie ALTER COLUMN id RESTART WITH 5;