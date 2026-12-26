CREATE ROLE scratch_temp_role;

SELECT count(*) FROM pg_roles WHERE rolname = 'scratch_temp_role';

DROP ROLE scratch_temp_role;

SELECT count(*) FROM pg_roles WHERE rolname = 'scratch_temp_role';
