CREATE TABLE events (
    id int NOT NULL AUTO_INCREMENT,
    title VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    uuid VARCHAR(100) NOT NULL UNIQUE,
    code VARCHAR(100) NOT NULL,
    start_date timestamp,
    PRIMARY KEY (id),

    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
