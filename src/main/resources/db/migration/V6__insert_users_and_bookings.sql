

-- Defualt password is 'password' for the test users
INSERT INTO app_user (id, full_name, email, password_hash, role) VALUES
    (1, 'Site Admin', 'admin@email.com', '$2a$10$ckw8MW6SUE7fE0h.Vt368O46lXjNt.DRi7K5ua3ZG0aJ.SUb6HExi', 'ADMIN'),
    (2, 'Emma Clarke', 'user1@email.com', '$2a$10$ckw8MW6SUE7fE0h.Vt368O46lXjNt.DRi7K5ua3ZG0aJ.SUb6HExi', 'STUDENT'),
    (3, 'Liam Chen', 'user2@email.com', '$2a$10$ckw8MW6SUE7fE0h.Vt368O46lXjNt.DRi7K5ua3ZG0aJ.SUb6HExi', 'STUDENT');


INSERT INTO workshop (id, title, category, presenter, duration_minutes, capacity, start_time) VALUES
    (9, 'Interview Preparation', 'Career', 'James Wilson', 90, 2, '2027-08-20 13:00:00');


INSERT INTO booking (id, student_id, workshop_id, booked_at) VALUES
    (1, 2, 1, '2026-09-20 11:00:00');


INSERT INTO booking (id, student_id, workshop_id, booked_at) VALUES
    (2, 2, 9, '2026-11-10 14:00:00'),
    (3, 3, 9, '2026-11-10 14:05:00');
