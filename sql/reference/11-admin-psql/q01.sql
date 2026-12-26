CREATE ROLE scratch_reporter LOGIN;

SELECT rolname, rolcanlogin FROM pg_roles WHERE rolname = 'scratch_reporter';
