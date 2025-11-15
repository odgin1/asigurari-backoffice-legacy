DROP TABLE users;

CREATE TABLE users (
    id UUID NOT NULL PRIMARY KEY,
    internal_code VARCHAR(255),
    parent_internal_code VARCHAR(255),
    parent_user VARCHAR(255),
    parent_fullName VARCHAR(255),
    user_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    first_name VARCHAR(255) NOT NULL,
    contract_nr VARCHAR(255)
);

CREATE UNIQUE INDEX idx_users_username ON users(user_name);
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_users_last_name ON users(last_name);
CREATE INDEX idx_users_first_name ON users(first_name);
