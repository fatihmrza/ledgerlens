CREATE TABLE accounts(
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    currency VARCHAR(3) NOT NULL
);

CREATE TABLE categories(
    id VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    parentCategoryId VARCHAR(50));

CREATE TABLE transactions(
    id VARCHAR(50) PRIMARY KEY,
    categoryId VARCHAR(50) NOT NULL,
    accountId VARCHAR(50) NOT NULL,
    date TIMESTAMP NOT NULL,
    amount NUMERIC(19,2) NOT NULL,
    description VARCHAR(500)
);