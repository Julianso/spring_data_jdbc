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



CREATE TABLE IF NOT EXISTS itk_departments (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(512) UNIQUE NOT NULL
);

CREATE TABLE IF NOT EXISTS itk_employees (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(512) NOT NULL,
    last_name VARCHAR(512) NOT NULL,
    position VARCHAR(512) NOT NULL,
    salary DOUBLE NOT NULL,
    department_id BIGINT,
    FOREIGN KEY (department_id) REFERENCES itk_departments(id)
);

INSERT INTO itk_departments (id, name)
VALUES (1, 'radiotherapy department'),
       (2, 'abdominal department'),
       (3, 'chemotherapy department');

INSERT INTO itk_employees (id, first_name, last_name, position, salary, department_id)
VALUES (1, 'Diana', 'Stevenson', 'head nurse', 100000.0, 1),
       (2, 'John', 'Johnson', 'manager', 50000.0, 2),
       (3, 'Hanna', 'Cortney', 'doctor', 50000.0, 3);

CREATE TABLE IF NOT EXISTS itk_users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    first_name VARCHAR(512) NOT NULL,
    last_name VARCHAR(512) NOT NULL,
    email VARCHAR(512) NOT NULL,
    password VARCHAR(512) NOT NULL,
    role VARCHAR(512) NOT NULL,
    account_non_locked INT NOT NULL,
    failed_attempt INT NOT NULL
);

INSERT INTO itk_users (first_name, last_name, email, password, role, account_non_locked, failed_attempt)
VALUES ('first', 'last', 'test@test.test', '123', 'ROLE_ADMIN', 1, 0);