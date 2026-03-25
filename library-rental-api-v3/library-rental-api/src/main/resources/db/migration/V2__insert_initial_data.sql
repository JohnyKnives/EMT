INSERT INTO countries (id, name, continent) VALUES
(1, 'United Kingdom', 'Europe'),
(2, 'United States', 'North America'),
(3, 'Japan', 'Asia'),
(4, 'France', 'Europe');

INSERT INTO authors (id, created_at, updated_at, name, surname, country_id) VALUES
(1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'J.R.R.', 'Tolkien', 1),
(2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'George', 'Orwell', 1),
(3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Haruki', 'Murakami', 3),
(4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Victor', 'Hugo', 4),
(5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'F. Scott', 'Fitzgerald', 2);

INSERT INTO books (id, created_at, updated_at, name, category, author_id, state, available_copies) VALUES
(1, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'The Hobbit', 'FANTASY', 1, 'GOOD', 7),
(2, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, '1984', 'CLASSICS', 2, 'GOOD', 4),
(3, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Kafka on the Shore', 'NOVEL', 3, 'GOOD', 3),
(4, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'Les Miserables', 'DRAMA', 4, 'BAD', 0),
(5, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP, 'The Great Gatsby', 'CLASSICS', 5, 'GOOD', 6);

SELECT setval('countries_id_seq', (SELECT MAX(id) FROM countries));
SELECT setval('authors_id_seq', (SELECT MAX(id) FROM authors));
SELECT setval('books_id_seq', (SELECT MAX(id) FROM books));
