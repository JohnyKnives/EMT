CREATE TABLE countries (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    continent VARCHAR(255) NOT NULL
);

CREATE TABLE authors (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    name VARCHAR(255) NOT NULL,
    surname VARCHAR(255) NOT NULL,
    country_id BIGINT NOT NULL,
    CONSTRAINT fk_authors_country FOREIGN KEY (country_id) REFERENCES countries (id)
);

CREATE TABLE books (
    id BIGSERIAL PRIMARY KEY,
    created_at TIMESTAMP NOT NULL,
    updated_at TIMESTAMP NOT NULL,
    name VARCHAR(255) NOT NULL,
    category VARCHAR(50) NOT NULL,
    author_id BIGINT NOT NULL,
    state VARCHAR(50) NOT NULL,
    available_copies INTEGER NOT NULL,
    CONSTRAINT fk_books_author FOREIGN KEY (author_id) REFERENCES authors (id),
    CONSTRAINT chk_books_category CHECK (category IN ('NOVEL', 'THRILER', 'HISTORY', 'FANTASY', 'BIOGRAPHY', 'CLASSICS', 'DRAMA')),
    CONSTRAINT chk_books_state CHECK (state IN ('GOOD', 'BAD')),
    CONSTRAINT chk_books_available_copies CHECK (available_copies >= 0)
);
