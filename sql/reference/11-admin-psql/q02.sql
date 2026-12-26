CREATE ROLE scratch_reporter LOGIN;

GRANT SELECT ON products TO scratch_reporter;

SELECT has_table_privilege('scratch_reporter', 'products', 'select') AS can_select;
