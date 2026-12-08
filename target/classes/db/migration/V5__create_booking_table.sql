CREATE TABLE booking
(
    id          BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id  BIGINT   NOT NULL,
    workshop_id BIGINT   NOT NULL,
    booked_at   DATETIME NOT NULL,
    CONSTRAINT fk_booking_student FOREIGN KEY (student_id) REFERENCES app_user (id),
    CONSTRAINT fk_booking_workshop FOREIGN KEY (workshop_id) REFERENCES workshop (id),
    CONSTRAINT uq_student_workshop UNIQUE (student_id, workshop_id)
);
