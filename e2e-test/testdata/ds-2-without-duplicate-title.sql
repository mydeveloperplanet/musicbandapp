-- DS-2 Repertoire without duplicate title
-- DS-1 without S5 (I Will Survive by The Hermes House Band).

INSERT INTO label (name) VALUES
    ('Disco'),
    ('funk'),
    ('Medley'),
    ('Toegift');

INSERT INTO song (artist, title, length_seconds) VALUES
    ('Bruno Mars', 'Treasure', 178),
    ('Bruno Mars', 'Uptown Funk', 270),
    ('Chic', 'le freak', 210),
    ('Gloria Gaynor', 'I Will Survive', 195);

INSERT INTO song_label (song_id, label_id)
SELECT s.id, l.id
  FROM (VALUES
        ('Bruno Mars', 'Uptown Funk', 'funk'),
        ('Bruno Mars', 'Uptown Funk', 'Disco'),
        ('Chic', 'le freak', 'Toegift'),
        ('Gloria Gaynor', 'I Will Survive', 'Disco')
       ) AS v (artist, title, label)
  JOIN song s ON s.artist = v.artist AND s.title = v.title
  JOIN label l ON l.name = v.label;
