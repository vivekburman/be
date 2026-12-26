SELECT 'students table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'students'
)
UNION ALL
SELECT 'courses table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'courses'
)
UNION ALL
SELECT 'enrollments table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'enrollments'
)
UNION ALL
SELECT 'students needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'students' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'courses needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'courses' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'students.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'students' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'courses.title must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'courses' AND column_name = 'title' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'enrollments.enrolled_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'enrollments' AND column_name = 'enrolled_at' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'enrollments.student_id must be a FOREIGN KEY referencing students'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'enrollments' AND kcu.column_name = 'student_id'
    AND ccu.table_name = 'students'
)
UNION ALL
SELECT 'enrollments.course_id must be a FOREIGN KEY referencing courses'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'enrollments' AND kcu.column_name = 'course_id'
    AND ccu.table_name = 'courses'
)
UNION ALL
SELECT 'enrollments needs a composite PRIMARY KEY on exactly (student_id, course_id)'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'enrollments' AND con.contype = 'p'
    AND (
      SELECT array_agg(att.attname ORDER BY att.attname)
      FROM pg_attribute att
      WHERE att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
    ) = ARRAY['course_id', 'student_id']::name[]
);
