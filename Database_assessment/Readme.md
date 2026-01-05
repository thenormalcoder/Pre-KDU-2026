use streamflix;

query-1
SELECT c.title,cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id
where cat.category_name='Documentaries' and c.release_year=2024 and c.rating>8.0;


query-2

select title,rating+views_in_millions as success_score from content where rating+views_in_millions>100;