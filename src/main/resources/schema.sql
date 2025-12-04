CREATE TABLE book_details (
    book_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    description TEXT,
    publisher VARCHAR(255),
    author VARCHAR(255)
);