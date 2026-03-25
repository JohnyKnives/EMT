CREATE TABLE activity_logs (
    id BIGSERIAL PRIMARY KEY,
    book_name VARCHAR(255) NOT NULL,
    event_time TIMESTAMP NOT NULL,
    event_type VARCHAR(50) NOT NULL
);

CREATE OR REPLACE VIEW vw_book_overview AS
SELECT
    b.id AS id,
    b.name AS name,
    b.category AS category,
    b.state AS state,
    b.available_copies AS available_copies,
    CONCAT(a.name, ' ', a.surname) AS author_full_name,
    c.name AS country_name
FROM books b
JOIN authors a ON a.id = b.author_id
JOIN countries c ON c.id = a.country_id;

CREATE MATERIALIZED VIEW mv_book_category_stats AS
SELECT
    b.category AS category,
    COUNT(*) AS total_books,
    COALESCE(SUM(b.available_copies), 0) AS total_available_copies,
    SUM(CASE WHEN b.state = 'BAD' THEN 1 ELSE 0 END) AS bad_condition_books
FROM books b
GROUP BY b.category;

CREATE UNIQUE INDEX idx_mv_book_category_stats_category
    ON mv_book_category_stats (category);
