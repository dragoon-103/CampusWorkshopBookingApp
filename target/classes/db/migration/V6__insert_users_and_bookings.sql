

INSERT INTO app_user (id, full_name, email, password_hash, role) VALUES
    (1, 'Site Admin', 'admin@college.ca', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', 'ADMIN'),
    (2, 'Emma Clarke', 'emma.clarke@college.ca', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', 'STUDENT'),
    (3, 'Liam Chen', 'liam.chen@college.ca', '$2a$10$8.UnVuG9HHgffUDAlk8qfOuVGkqRzgVymGe07xd00DMxs.AQubh4a', 'STUDENT');


INSERT INTO workshop (id, title, category, presenter, duration_minutes, capacity, start_time) VALUES
    (9, 'Interview Preparation', 'Career', 'James Wilson', 90, 2, '2027-08-20 13:00:00');


INSERT INTO booking (id, student_id, workshop_id, booked_at) VALUES
    (1, 2, 1, '2026-09-20 11:00:00');


INSERT INTO booking (id, student_id, workshop_id, booked_at) VALUES
    (2, 2, 9, '2026-11-10 14:00:00'),
    (3, 3, 9, '2026-11-10 14:05:00');
