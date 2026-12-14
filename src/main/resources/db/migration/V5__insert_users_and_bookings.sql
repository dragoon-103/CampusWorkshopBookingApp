INSERT INTO app_user(full_name, email, password_hash, role) VALUES
('Admin', 'admin@email.com', 'password', 'ADMIN'),
('Demo User1', 'user1@email.com', 'password', 'STUDENT'),
('Demo User2', 'user2@email.com', 'password', 'STUDENT');

-- we have 8 sample workshops in the database, so 1-8 will be the ID
INSERT INTO booking(student_id, workshop_id, booked_at) VALUES
('2', '1', '2027-01-10 09:00:00'),
('2', '2', '2027-01-10 09:00:00'),
('3', '3', '2027-01-10 09:00:00');