CREATE TABLE scratch_seq_demo (id SERIAL PRIMARY KEY, label TEXT);
INSERT INTO scratch_seq_demo (label) VALUES ('a');
SAVEPOINT sp1;
INSERT INTO scratch_seq_demo (label) VALUES ('b');
ROLLBACK TO SAVEPOINT sp1;
INSERT INTO scratch_seq_demo (label) VALUES ('c');

SELECT id, label FROM scratch_seq_demo ORDER BY id;
