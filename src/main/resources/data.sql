CREATE TABLE IF NOT EXISTS itk_books (
   id BIGINT AUTO_INCREMENT PRIMARY KEY,
   title VARCHAR(512) NOT NULL,
   author VARCHAR(512) NOT NULL,
   publication_year INT NOT NULL
);

INSERT INTO itk_books (title, author, publication_year) VALUES
('title 1', 'author 1', 2021),
('title 2', 'author 2', 2022),
('title 3', 'author 3', 2023),
('title 4', 'author 4', 2024),
('title 5', 'author 5', 2025);