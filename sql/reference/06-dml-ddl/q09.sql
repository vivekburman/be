CREATE TABLE scratch_delete_demo (id SERIAL PRIMARY KEY, label TEXT);
INSERT INTO scratch_delete_demo (label) VALUES ('a'), ('b'), ('c');
DELETE FROM scratch_delete_demo;
INSERT INTO scratch_delete_demo (label) VALUES ('next_row');

CREATE TABLE scratch_truncate_demo (id SERIAL PRIMARY KEY, label TEXT);
INSERT INTO scratch_truncate_demo (label) VALUES ('a'), ('b'), ('c');
TRUNCATE TABLE scratch_truncate_demo RESTART IDENTITY;
INSERT INTO scratch_truncate_demo (label) VALUES ('next_row');

SELECT 'delete' AS method, id FROM scratch_delete_demo
UNION ALL
SELECT 'truncate' AS method, id FROM scratch_truncate_demo
ORDER BY method;
