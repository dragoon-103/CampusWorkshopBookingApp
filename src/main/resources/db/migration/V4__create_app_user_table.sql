CREATE TABLE app_user
(
    id            BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name     VARCHAR(100) NOT NULL,
    email         VARCHAR(120) NOT NULL UNIQUE,
    password_hash VARCHAR(100) NOT NULL,
    role          VARCHAR(20)  NOT NULL
);
CREATE TABLE booking
(
    id               BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id       BIGINT NOT NULL,
    workshop_id      BIGINT  NOT NULL,
    booked_at        DATETIME NOT NULL,

    FOREIGN KEY (student_id) REFERENCES app_user(id),
    FOREIGN KEY (workshop_id) REFERENCES workshop(id)
);