-- Each SELECT below returns a row (a violation message) only when that
-- requirement is NOT met. Zero rows out of this whole script means PASS.
-- These are plain metadata queries -- they never error even if a table or
-- column you'd expect is missing, they just find nothing to check and the
-- relevant row below fires.

SELECT 'users table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables
  WHERE table_schema = 'design' AND table_name = 'users'
)
UNION ALL
SELECT 'posts table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables
  WHERE table_schema = 'design' AND table_name = 'posts'
)
UNION ALL
SELECT 'users needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'users' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'posts needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'posts' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'users.username must exist, be NOT NULL, and be UNIQUE'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'UNIQUE'
  WHERE c.table_schema = 'design' AND c.table_name = 'users' AND c.column_name = 'username' AND c.is_nullable = 'NO'
)
UNION ALL
SELECT 'users.email must exist, be NOT NULL, and be UNIQUE'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'UNIQUE'
  WHERE c.table_schema = 'design' AND c.table_name = 'users' AND c.column_name = 'email' AND c.is_nullable = 'NO'
)
UNION ALL
SELECT 'posts.title must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'posts' AND column_name = 'title' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'posts.body must exist'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'posts' AND column_name = 'body'
)
UNION ALL
SELECT 'posts.created_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'posts' AND column_name = 'created_at' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'posts.user_id must exist, be NOT NULL, and be a FOREIGN KEY referencing users'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  WHERE c.table_schema = 'design' AND c.table_name = 'posts' AND c.column_name = 'user_id'
    AND c.is_nullable = 'NO' AND ccu.table_name = 'users'
);
