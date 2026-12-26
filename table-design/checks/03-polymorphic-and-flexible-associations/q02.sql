SELECT 'payment_methods table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'payment_methods'
)
UNION ALL
SELECT 'credit_cards table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'credit_cards'
)
UNION ALL
SELECT 'bank_accounts table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'bank_accounts'
)
UNION ALL
SELECT 'payment_methods needs a PRIMARY KEY on payment_method_id'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  JOIN pg_attribute att ON att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
  WHERE nsp.nspname = 'design' AND rel.relname = 'payment_methods'
    AND con.contype = 'p' AND att.attname = 'payment_method_id'
)
UNION ALL
SELECT 'payment_methods.user_id must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'payment_methods' AND column_name = 'user_id' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'payment_methods.method_type must exist, be NOT NULL, and be CHECKed to credit_card/bank_account'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  WHERE c.table_schema = 'design' AND c.table_name = 'payment_methods' AND c.column_name = 'method_type' AND c.is_nullable = 'NO'
) OR NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'payment_methods' AND con.contype = 'c'
    AND pg_get_constraintdef(con.oid) ILIKE '%credit_card%' AND pg_get_constraintdef(con.oid) ILIKE '%bank_account%'
)
UNION ALL
SELECT 'credit_cards.payment_method_id must be both the PRIMARY KEY and a FOREIGN KEY referencing payment_methods, ON DELETE CASCADE'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint pk
  JOIN pg_class rel ON rel.oid = pk.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  JOIN pg_attribute att ON att.attrelid = pk.conrelid AND att.attnum = ANY(pk.conkey)
  WHERE nsp.nspname = 'design' AND rel.relname = 'credit_cards' AND pk.contype = 'p' AND att.attname = 'payment_method_id'
) OR NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'credit_cards' AND kcu.column_name = 'payment_method_id'
    AND ccu.table_name = 'payment_methods' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'credit_cards.last4 must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'credit_cards' AND column_name = 'last4' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'credit_cards.expires_on must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'credit_cards' AND column_name = 'expires_on' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'bank_accounts.payment_method_id must be both the PRIMARY KEY and a FOREIGN KEY referencing payment_methods, ON DELETE CASCADE'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint pk
  JOIN pg_class rel ON rel.oid = pk.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  JOIN pg_attribute att ON att.attrelid = pk.conrelid AND att.attnum = ANY(pk.conkey)
  WHERE nsp.nspname = 'design' AND rel.relname = 'bank_accounts' AND pk.contype = 'p' AND att.attname = 'payment_method_id'
) OR NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'bank_accounts' AND kcu.column_name = 'payment_method_id'
    AND ccu.table_name = 'payment_methods' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'bank_accounts.account_last4 must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'bank_accounts' AND column_name = 'account_last4' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'bank_accounts.routing_number must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'bank_accounts' AND column_name = 'routing_number' AND is_nullable = 'NO'
);
