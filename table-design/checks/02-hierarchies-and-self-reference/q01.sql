SELECT 'employees table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'employees'
)
UNION ALL
SELECT 'employees needs a PRIMARY KEY on employee_id'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  JOIN pg_attribute att ON att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
  WHERE nsp.nspname = 'design' AND rel.relname = 'employees'
    AND con.contype = 'p' AND att.attname = 'employee_id'
)
UNION ALL
SELECT 'employees.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'employees' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'employees.manager_id must exist, be nullable, and be a FOREIGN KEY referencing employees'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  WHERE c.table_schema = 'design' AND c.table_name = 'employees' AND c.column_name = 'manager_id'
    AND c.is_nullable = 'YES' AND ccu.table_name = 'employees'
)
UNION ALL
SELECT 'employees.manager_id''s foreign key must be ON DELETE SET NULL'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'employees' AND kcu.column_name = 'manager_id'
    AND rc.delete_rule = 'SET NULL'
)
UNION ALL
SELECT 'employees needs a CHECK constraint preventing manager_id from equaling employee_id'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'employees' AND con.contype = 'c'
    AND (
      SELECT array_agg(att.attname ORDER BY att.attname)
      FROM pg_attribute att
      WHERE att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
    ) @> ARRAY['employee_id', 'manager_id']::name[]
);
