SELECT 'users table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'users'
)
UNION ALL
SELECT 'conversations table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'conversations'
)
UNION ALL
SELECT 'conversation_participants table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'conversation_participants'
)
UNION ALL
SELECT 'messages table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'messages'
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
SELECT 'conversations.created_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'conversations' AND column_name = 'created_at' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'conversation_participants.conversation_id must be a FOREIGN KEY referencing conversations, ON DELETE CASCADE'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'conversation_participants' AND kcu.column_name = 'conversation_id'
    AND ccu.table_name = 'conversations' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'conversation_participants.user_id must be a FOREIGN KEY referencing users, ON DELETE CASCADE'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.key_column_usage kcu
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  JOIN information_schema.referential_constraints rc
    ON rc.constraint_name = tc.constraint_name AND rc.constraint_schema = tc.table_schema
  WHERE kcu.table_schema = 'design' AND kcu.table_name = 'conversation_participants' AND kcu.column_name = 'user_id'
    AND ccu.table_name = 'users' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'conversation_participants needs a composite PRIMARY KEY on exactly (conversation_id, user_id)'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  WHERE nsp.nspname = 'design' AND rel.relname = 'conversation_participants' AND con.contype = 'p'
    AND (
      SELECT array_agg(att.attname ORDER BY att.attname)
      FROM pg_attribute att
      WHERE att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
    ) = ARRAY['conversation_id', 'user_id']::name[]
)
UNION ALL
SELECT 'messages.conversation_id must exist, be NOT NULL, and be a FOREIGN KEY referencing conversations, ON DELETE CASCADE'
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
  WHERE c.table_schema = 'design' AND c.table_name = 'messages' AND c.column_name = 'conversation_id'
    AND c.is_nullable = 'NO' AND ccu.table_name = 'conversations' AND rc.delete_rule = 'CASCADE'
)
UNION ALL
SELECT 'messages.sender_id must exist, be NOT NULL, and be a FOREIGN KEY referencing users'
WHERE NOT EXISTS (
  SELECT 1
  FROM information_schema.columns c
  JOIN information_schema.key_column_usage kcu
    ON kcu.table_schema = c.table_schema AND kcu.table_name = c.table_name AND kcu.column_name = c.column_name
  JOIN information_schema.table_constraints tc
    ON tc.constraint_name = kcu.constraint_name AND tc.table_schema = kcu.table_schema AND tc.constraint_type = 'FOREIGN KEY'
  JOIN information_schema.constraint_column_usage ccu
    ON ccu.constraint_name = tc.constraint_name AND ccu.table_schema = tc.table_schema
  WHERE c.table_schema = 'design' AND c.table_name = 'messages' AND c.column_name = 'sender_id'
    AND c.is_nullable = 'NO' AND ccu.table_name = 'users'
)
UNION ALL
SELECT 'messages.body must exist and be NOT NULL'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'messages' AND column_name = 'body' AND is_nullable = 'NO'
)
UNION ALL
SELECT 'messages.sent_at must exist and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'messages' AND column_name = 'sent_at' AND column_default IS NOT NULL
);
