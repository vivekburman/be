SELECT 'projects table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'projects'
)
UNION ALL
SELECT 'users table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'users'
)
UNION ALL
SELECT 'tasks table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'tasks'
)
UNION ALL
SELECT 'projects.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'projects' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'users.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'users' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'tasks.project_id must exist, be NOT NULL, and be a FOREIGN KEY referencing projects'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  WHERE c.table_schema = 'design' AND c.table_name = 'tasks' AND c.column_name = 'project_id'
    AND c.is_nullable = 'NO' AND ccu.table_name = 'projects'
)
UNION ALL
SELECT 'tasks.title must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'tasks' AND column_name = 'title' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'tasks.created_by must exist, be nullable, and be a FOREIGN KEY referencing users, ON DELETE SET NULL'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE c.table_schema = 'design' AND c.table_name = 'tasks' AND c.column_name = 'created_by'
    AND c.is_nullable = 'YES' AND ccu.table_name = 'users' AND rc.delete_rule = 'SET NULL'
)
UNION ALL
SELECT 'tasks.created_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'tasks' AND column_name = 'created_at' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'tasks.deleted_at must exist and be nullable'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'tasks' AND column_name = 'deleted_at' AND is_nullable = 'YES'
)
UNION ALL
SELECT 'tasks needs a UNIQUE partial index on (project_id, title) WHERE deleted_at IS NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM pg_indexes
  WHERE schemaname = 'design' AND tablename = 'tasks'
    AND indexdef ILIKE '%UNIQUE%' AND indexdef ILIKE '%project_id%' AND indexdef ILIKE '%title%'
    AND indexdef ILIKE '%deleted_at IS NULL%'
);
