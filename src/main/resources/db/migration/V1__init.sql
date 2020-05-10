DROP TABLE if exists user;
DROP TABLE if exists post;

CREATE TABLE user (
    id int NOT NULL AUTO_INCREMENT,
    email VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(50) NOT NULL,
    PRIMARY KEY (id),
    created DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE post (
    id int NOT NULL AUTO_INCREMENT,
    title VARCHAR(50) NOT NULL,
    body VARCHAR(1000) NOT NULL,
    subtitle VARCHAR(250),
    video VARCHAR(255),
    preview VARCHAR(255),
    PRIMARY KEY (id),

    created_by VARCHAR(50),
    created_at VARCHAR(50),
    modified_by VARCHAR(50),
    modified_at VARCHAR(50)
);