ALTER TABLE workshop
ADD COLUMN start_time DATETIME NULL;

UPDATE workshop
SET start_time = '2027-01-10 09:00:00'
WHERE start_time IS NULL;

ALTER TABLE workshop
MODIFY COLUMN start_time DATETIME NOT NULL;