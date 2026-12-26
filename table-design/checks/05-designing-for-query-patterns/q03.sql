SELECT 'daily_sales_summary table is missing'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.tables WHERE table_schema = 'design' AND table_name = 'daily_sales_summary'
)
UNION ALL
SELECT 'daily_sales_summary needs a PRIMARY KEY on sale_date'
WHERE NOT EXISTS (
  SELECT 1
  FROM pg_constraint con
  JOIN pg_class rel ON rel.oid = con.conrelid
  JOIN pg_namespace nsp ON nsp.oid = rel.relnamespace
  JOIN pg_attribute att ON att.attrelid = con.conrelid AND att.attnum = ANY(con.conkey)
  WHERE nsp.nspname = 'design' AND rel.relname = 'daily_sales_summary'
    AND con.contype = 'p' AND att.attname = 'sale_date'
)
UNION ALL
SELECT 'daily_sales_summary.total_sales must exist, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'daily_sales_summary' AND column_name = 'total_sales'
    AND is_nullable = 'NO' AND column_default IS NOT NULL
)
UNION ALL
SELECT 'daily_sales_summary.order_count must exist, be NOT NULL, and have a default value'
WHERE NOT EXISTS (
  SELECT 1 FROM information_schema.columns
  WHERE table_schema = 'design' AND table_name = 'daily_sales_summary' AND column_name = 'order_count'
    AND is_nullable = 'NO' AND column_default IS NOT NULL
);
