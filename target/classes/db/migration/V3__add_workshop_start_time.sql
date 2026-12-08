ALTER TABLE workshop ADD COLUMN start_time DATETIME NULL;


UPDATE workshop SET start_time = '2026-10-01 10:00:00' WHERE id = 1;
UPDATE workshop SET start_time = '2026-10-15 14:00:00' WHERE id = 2;


UPDATE workshop SET start_time = '2027-05-10 09:30:00' WHERE id = 3;
UPDATE workshop SET start_time = '2027-05-15 13:00:00' WHERE id = 4;
UPDATE workshop SET start_time = '2027-06-01 11:00:00' WHERE id = 5;
UPDATE workshop SET start_time = '2027-06-10 15:00:00' WHERE id = 6;
UPDATE workshop SET start_time = '2027-07-05 10:00:00' WHERE id = 7;
UPDATE workshop SET start_time = '2027-07-20 14:00:00' WHERE id = 8;

ALTER TABLE workshop MODIFY COLUMN start_time DATETIME NOT NULL;
