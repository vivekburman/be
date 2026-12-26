CREATE ROLE scratch_readonly;
CREATE ROLE scratch_alice LOGIN;

GRANT SELECT ON products TO scratch_readonly;
GRANT scratch_readonly TO scratch_alice;

SELECT has_table_privilege('scratch_alice', 'products', 'select') AS alice_can_select;

SELECT pg_has_role('scratch_alice', 'scratch_readonly', 'member') AS alice_is_member;
