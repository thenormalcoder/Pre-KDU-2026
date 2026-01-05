# Database Module — StreamFlix Exercise

## Problem statement
Create the `streamflix` schema, insert sample data, and run the following queries:
1. Basic JOIN — list content with category names.
2. Top performers — list content sorted by views (desc).
3. Category analytics — average rating per category.
4. High-rated content — rating > 8.5 and views > 100.
5. Index demonstration — EXPLAIN ANALYZE before and after creating index on `content(category_id)`.

## DB environment
- MySQL version: <MySQL-version, e.g., 8.0.33>
- DB name used: `streamflix`
- File: `queries.sql` contains CREATE/INSERT/SELECT/EXPLAIN commands.

---

## Files included
- `queries.sql` — SQL statements used (create tables, insert data, run queries).
- `screenshots/` — images showing SQL and results:
  - `query1_join_result.png`
  - `query2_views_result.png`
  - `query3_avg_rating_result.png`
  - `query4_high_rated_result.png`
  - `explain_before_index.png`
  - `explain_after_index.png`

---

## Queries and Outputs

### Query 1 — Content with Categories (JOIN)
```sql
SELECT c.content_id, c.title, cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id
ORDER BY c.content_id;

Query 2 — Top performers (by views desc)
SELECT title, rating, views_in_millions AS views
FROM content
ORDER BY views_in_millions DESC;


Query 3 — Average rating per category
SELECT cat.category_name,
       ROUND(AVG(c.rating), 2) AS average_rating,
       COUNT(*) AS items_in_category
FROM content c
JOIN category cat ON c.category_id = cat.category_id
GROUP BY cat.category_id, cat.category_name
ORDER BY average_rating DESC;



Query 4 — High-rated & high-views
SELECT c.title, c.rating, c.views_in_millions AS views, cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id
WHERE c.rating > 8.5 AND c.views_in_millions > 100
ORDER BY c.views_in_millions DESC;


Query 5 — EXPLAIN ANALYZE before & after index
-- Before index
EXPLAIN ANALYZE
SELECT c.content_id, c.title, cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id;

-- Create index
CREATE INDEX idx_category_id ON content(category_id);

-- After index
EXPLAIN ANALYZE
SELECT c.content_id, c.title, cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id;


Explanation (concept question):
Creating idx_category_id gives MySQL an index to quickly find rows in content matching a category_id rather than scanning the full content table. For large tables the index reduces row reads and lowers execution time for the join. For very small tables the difference may be negligible because a full table scan is cheap.




Why #1: Why do we use Foreign Keys?

Foreign keys ensure referential integrity — they guarantee that a referenced value actually exists in the parent table.
If someone tries to insert a content record with category_id = 999 (which does not exist in the category table), the foreign key prevents the insert and protects the database from:

invalid category references

orphaned records

inconsistent or corrupted data

Without a foreign key, we could easily end up with content belonging to categories that don’t exist, breaking application logic.

Why #2: Why is ACID important for this database?

ACID ensures safe, consistent updates when many users access the system at the same time.
If 1000 users try to watch Stranger Adventures simultaneously, the system must update views_in_millions without errors.

Without ACID:

lost updates could occur (updates overwrite each other)

dirty reads could show temporary incorrect values

inconsistent view counts might appear

partial writes may corrupt data if the system crashes mid-update

With ACID, updates are isolated, reliable, and either fully complete or fully rolled back — ensuring accurate view counts for StreamFlix.

Why #3: Why would we create an index on category_id?

When the StreamFlix homepage loads and runs many queries like:

SELECT * FROM content WHERE category_id = X;


An index on category_id allows MySQL to:

instantly locate matching rows instead of scanning the whole table

significantly reduce disk reads

return results faster, especially as the content table grows

In large-scale systems, this can reduce load times from seconds to milliseconds, making category-based browsing (e.g., Movies, Anime, Series) extremely fast.


assessment part

use streamflix;

query-1
SELECT c.title,cat.category_name
FROM content c
JOIN category cat ON c.category_id = cat.category_id
where cat.category_name='Documentaries' and c.release_year=2024 and c.rating>8.0;


query-2

select title,rating+views_in_millions as success_score from content where rating+views_in_millions>100;