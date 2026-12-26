CREATE ROLE scratch_limited LOGIN CONNECTION LIMIT 5;

SELECT rolname, rolconnlimit FROM pg_roles WHERE rolname = 'scratch_limited';

ALTER ROLE scratch_limited CONNECTION LIMIT 10;

SELECT rolname, rolconnlimit FROM pg_roles WHERE rolname = 'scratch_limited';
