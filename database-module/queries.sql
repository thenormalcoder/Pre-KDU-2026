CREATE DATABASE streamflix;
 use streamflix;
 CREATE TABLE category (
    category_id INT AUTO_INCREMENT PRIMARY KEY,
    category_name VARCHAR(100) NOT NULL,
    description TEXT
);


CREATE TABLE content (
    content_id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    rating DECIMAL(3,1) CHECK (rating >= 0 AND rating <= 10),
    views_in_millions DECIMAL(10,2),
    release_year INTEGER,
    category_id INTEGER,
    FOREIGN KEY (category_id) REFERENCES category(category_id)
);



INSERT INTO category (category_name, description) VALUES
('Movies', 'Feature-length films'),
('Series', 'Multi-episode TV shows'),
('Documentaries', 'Non-fiction educational content'),
('Anime', 'Japanese animated content');


INSERT INTO content (title, rating, views_in_millions, release_year, category_id) VALUES
('Stranger Adventures', 8.7, 142.50, 2023, 2),
('The Cosmic Heist', 7.9, 89.30, 2024, 1),
('Planet Earth: Oceans', 9.2, 201.75, 2023, 3),
('Code Warriors', 8.1, 67.20, 2024, 2),
('Attack on Mars', 9.0, 156.80, 2023, 4),
('The Algorithm', 7.5, 45.60, 2024, 1),
('Wildlife Mysteries', 8.8, 178.90, 2024, 3),
('Cyberpunk Chronicles', 8.4, 123.45, 2023, 4);



SELECT c.content_id,c.title,cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id
ORDER BY c.content_id;


-- Query 2
SELECT title,rating,views_in_millions AS views
FROM content
ORDER BY views_in_millions DESC;


-- Query 3
SELECT cat.category_name,ROUND(AVG(c.rating), 2) AS average_rating,COUNT(*) AS items_in_category
FROM content c
JOIN category cat ON c.category_id = cat.category_id
GROUP BY cat.category_id, cat.category_name
ORDER BY average_rating DESC;

-- Query 4
SELECT c.title,
       c.rating,
       c.views_in_millions AS views,
       cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id
WHERE c.rating > 8.5
  AND c.views_in_millions > 100
ORDER BY c.views_in_millions DESC;

EXPLAIN ANALYZE
SELECT c.content_id, c.title, cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id;

CREATE INDEX idx_category_id ON content(category_id);
DROP INDEX idx_category_id ON content;


EXPLAIN ANALYZE
SELECT c.content_id, c.title, cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id;