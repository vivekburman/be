SELECT 'tickets table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'tickets'
)
UNION ALL
SELECT 'projects table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'projects'
)
UNION ALL
SELECT 'tasks table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'tasks'
)
UNION ALL
SELECT 'attachments table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'attachments'
)
UNION ALL
SELECT 'tickets.subject must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'tickets' AND column_name = 'subject' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'projects.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'projects' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'tasks.title must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'tasks' AND column_name = 'title' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'attachments.file_url must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'attachments' AND column_name = 'file_url' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'attachments.ticket_id must exist, be nullable, and be a FOREIGN KEY referencing tickets, ON DELETE CASCADE'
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
  WHERE c.table_schema = 'design' AND c.table_name = 'attachments' AND c.column_name = 'ticket_id'
    AND c.is_nullable = 'YES' AND ccu.table_name = 'tickets' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'attachments.project_id must exist, be nullable, and be a FOREIGN KEY referencing projects, ON DELETE CASCADE'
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
  WHERE c.table_schema = 'design' AND c.table_name = 'attachments' AND c.column_name = 'project_id'
    AND c.is_nullable = 'YES' AND ccu.table_name = 'projects' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'attachments.task_id must exist, be nullable, and be a FOREIGN KEY referencing tasks, ON DELETE CASCADE'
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
  WHERE c.table_schema = 'design' AND c.table_name = 'attachments' AND c.column_name = 'task_id'
    AND c.is_nullable = 'YES' AND ccu.table_name = 'tasks' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'attachments needs a CHECK constraint ensuring exactly one of ticket_id/project_id/task_id is set'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'attachments' AND con.contype = 'c'
    AND (
      SELECT array_agg(att.attname ORDER BY att.attname)
      FROM pg_attribute att
      WHERE att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
    ) = ARRAY['project_id', 'task_id', 'ticket_id']::name[]
);
