SELECT 'users table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'users'
)
UNION ALL
SELECT 'trips table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'trips'
)
UNION ALL
SELECT 'users.name must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'users' AND column_name = 'name' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'trips needs a PRIMARY KEY'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.table_constraints
  WHERE table_schema = 'design' AND table_name = 'trips' AND constraint_type = 'PRIMARY KEY'
)
UNION ALL
SELECT 'trips.rider_id must exist, be NOT NULL, and be a FOREIGN KEY referencing users'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  WHERE c.table_schema = 'design' AND c.table_name = 'trips' AND c.column_name = 'rider_id'
    AND c.is_nullable = 'NO' AND ccu.table_name = 'users'
)
UNION ALL
SELECT 'trips.driver_id must exist, be nullable, and be a FOREIGN KEY referencing users'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  WHERE c.table_schema = 'design' AND c.table_name = 'trips' AND c.column_name = 'driver_id'
    AND c.is_nullable = 'YES' AND ccu.table_name = 'users'
)
UNION ALL
SELECT 'trips.status must exist, be NOT NULL, and be CHECKed to the five trip states'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'trips' AND column_name = 'status' AND is_nullable = 'NO'
) OR NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'trips' AND con.contype = 'c'
    AND pg_get_constraintdef(con.oid) ILIKE '%requested%'
    AND pg_get_constraintdef(con.oid) ILIKE '%matched%'
    AND pg_get_constraintdef(con.oid) ILIKE '%in_progress%'
    AND pg_get_constraintdef(con.oid) ILIKE '%completed%'
    AND pg_get_constraintdef(con.oid) ILIKE '%cancelled%'
)
UNION ALL
SELECT 'trips.requested_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'trips' AND column_name = 'requested_at' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'trips.completed_at must exist and be nullable'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'trips' AND column_name = 'completed_at' AND is_nullable = 'YES'
)
UNION ALL
SELECT 'trips.fare_amount must exist and be nullable'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'trips' AND column_name = 'fare_amount' AND is_nullable = 'YES'
);
