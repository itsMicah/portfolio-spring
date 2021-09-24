CREATE TABLE events (
    id int NOT NULL AUTO_INCREMENT,
    title VARCHAR(50) NOT NULL UNIQUE,
    description VARCHAR(255),
    uuid VARCHAR(100) NOT NULL UNIQUE,
    code VARCHAR(100) NOT NULL,
    start_date timestamp,
    active bool default true,
    raffle bool default true,
    event_program VARCHAR(255),
    event_banner VARCHAR(255),
    event_survey VARCHAR(255),
    PRIMARY KEY (id),

    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    updated_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE event_files (
     id int NOT NULL AUTO_INCREMENT,
     event_id int NOT NULL,
     file_id int NOT NULL,

     PRIMARY KEY (id),
     UNIQUE (event_id, file_id),

     created_at timestamp DEFAULT CURRENT_TIMESTAMP,
     modified_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);