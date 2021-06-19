DROP TABLE if exists user;
DROP TABLE if exists post;
DROP TABLE if exists tag;
DROP TABLE if exists post_tag;

CREATE TABLE user (
    id int NOT NULL AUTO_INCREMENT,
    email VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    name VARCHAR(50) NOT NULL,
    PRIMARY KEY (id),

    created timestamp DEFAULT CURRENT_TIMESTAMP,
    updated timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE post (
    id int NOT NULL AUTO_INCREMENT,
    title VARCHAR(50) NOT NULL,
    body VARCHAR(1000) NOT NULL,
    subtitle VARCHAR(250),
    youtube_video_id VARCHAR(100),
    sound_cloud_url VARCHAR(500),
    preview VARCHAR(255),
    featured bit,
    PRIMARY KEY (id),

    created_by VARCHAR(50),
    modified_by VARCHAR(50),

    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    modified_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE tag (
    id int NOT NULL AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    PRIMARY KEY (id),

    UNIQUE (name),

    created_by VARCHAR(50),
    modified_by VARCHAR(50),

    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    modified_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE post_tags (
    id int NOT NULL AUTO_INCREMENT,
    post_id int NOT NULL,
    tag_id int NOT NULL,

    PRIMARY KEY (id),
    UNIQUE (post_id, tag_id),

    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    modified_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE file (
    id int NOT NULL AUTO_INCREMENT,

    name VARCHAR(50),
    title VARCHAR(50),
    type VARCHAR(50),
    description VARCHAR(250),
    path VARCHAR(500),

    PRIMARY KEY (id),

    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    modified_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE slideshow (
    id int NOT NULL AUTO_INCREMENT,

    name VARCHAR(50),

    PRIMARY KEY (id),
    UNIQUE (name),

    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    modified_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE slide (
    id int NOT NULL AUTO_INCREMENT,
    location VARCHAR(250),

    PRIMARY KEY (id),

    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    modified_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE slideshow_slide (
    id int NOT NULL AUTO_INCREMENT,
    slide_id int NOT NULL,
    slideshow_id int NOT NULL,

    PRIMARY KEY (id),
    UNIQUE (slide_id, slideshow_id),

    created_at timestamp DEFAULT CURRENT_TIMESTAMP,
    modified_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE email (
     id int NOT NULL AUTO_INCREMENT,
     subject VARCHAR(100),
     header VARCHAR(100),
     preheader VARCHAR(100),
     button_text VARCHAR(100),
     button_link VARCHAR(100),
     title VARCHAR(200),
     subtitle VARCHAR(100),
     image_url VARCHAR(200),
     PRIMARY KEY (id),

     created_by VARCHAR(50),
     modified_by VARCHAR(50),

     created_at timestamp DEFAULT CURRENT_TIMESTAMP,
     modified_at timestamp DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
